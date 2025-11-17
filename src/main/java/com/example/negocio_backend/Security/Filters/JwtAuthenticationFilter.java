package com.example.negocio_backend.Security.Filters;


import com.example.negocio_backend.Entities.Client;
import com.example.negocio_backend.Entities.Role;
import com.example.negocio_backend.Repositories.ClientRepository;
import com.example.negocio_backend.Repositories.UserRepository;
import com.example.negocio_backend.Security.JwtService;
import com.example.negocio_backend.Security.TokenJwtConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class JwtAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    @Autowired
    @Lazy
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private UserRepository userRepository;

    public JwtAuthenticationFilter(){
        setFilterProcessesUrl("/auth/login");
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        try{
            Map<String, String> credentials = new ObjectMapper().readValue(request.getInputStream(), Map.class);
            String email= credentials.get("email");
            String password = credentials.get("password");

            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(email, password);
            return authenticationManager.authenticate(authenticationToken);
        } catch (Exception e) {
            throw new RuntimeException("Error leyendo las credenciales: "+e.getMessage());
        }
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication authResult) throws IOException, ServletException {
        User user = (User) authResult.getPrincipal();
        Client client= clientRepository.findByEmail(user.getUsername()).orElseThrow();
        com.example.negocio_backend.Entities.User user1 = userRepository.findByUsername(user.getUsername()).orElseThrow();
        String token = jwtService.generateToken(user.getUsername(), client.getIdentification(), user1.getRoles().stream()
                .map(Role::getName).collect(Collectors.toList()));

        Map<String, Object> body = new HashMap<>();
        body.put("token",  token);
        body.put("username", user.getUsername());
        body.put("message", "✅ Login exitoso");

        response.setContentType(TokenJwtConfig.CONTENT_TYPE);
        new ObjectMapper().writeValue(response.getOutputStream(), body);
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response,
                                              AuthenticationException failed)
            throws IOException, ServletException {

        Map<String, Object> body = new HashMap<>();
        body.put("message", "❌ Credenciales incorrectas");
        body.put("error", failed.getMessage());

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(TokenJwtConfig.CONTENT_TYPE);
        new ObjectMapper().writeValue(response.getOutputStream(), body);
    }
}
