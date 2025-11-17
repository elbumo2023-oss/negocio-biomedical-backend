package com.example.negocio_backend.Controllers;

import com.example.negocio_backend.Entities.Client;
import com.example.negocio_backend.Entities.Role;
import com.example.negocio_backend.Entities.User;
import com.example.negocio_backend.Repositories.ClientRepository;
import com.example.negocio_backend.Repositories.RoleRepository;
import com.example.negocio_backend.Repositories.UserRepository;
import com.example.negocio_backend.Security.JwtService;
import com.example.negocio_backend.Security.TokenJwtConfig;
import com.example.negocio_backend.Services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = {"http://localhost:80",
"http://179.49.34.37:5173", "http://localhost:5173"})
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    // 🔹 Registro de cliente (crea User + Client)
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        String name = request.get("name");
        String lastname = request.get("lastname");
        String password = request.get("password");
        String email = request.get("email");
        String phone = request.get("phone");
        String address = request.get("address");
        String city = request.get("city");
        String country = request.get("country");
        String identification = request.get("identification");

        if (userRepository.findByUsername(email).isPresent()) {
            response.put("message", "⚠️ El usuario ya existe");
            return response;
        }


        User user = new User();
        user.setUsername(email);
        user.setPassword(passwordEncoder.encode(password));

        Role role = roleRepository.findByName("ROLE_USER").orElseThrow();
        if (role == null) {
            role = new Role();
            role.setName("ROLE_USER");
            roleRepository.save(role);
        }

        user.setRoles(Collections.singletonList(role));
       User userRegistered=  userRepository.save(user);


        Client client = new Client();
        client.setName(name);
        client.setEmail(email);
        client.setPhone(phone);
        client.setAddress(address);
        client.setUser(user);
        client.setLastName(lastname);
        client.setCity(city);
        client.setIdentification(identification);
        client.setCountry(country);

        clientRepository.save(client);

        // Generar token JWT
        String token = jwtService.generateToken(email, identification, userRegistered.getRoles().stream().map(Role::getName).collect(Collectors.toList()));

        response.put("token",  token);
        response.put("username", email);
        response.put("message", " Cliente registrado exitosamente");
        return response;
    }

    // 🔹 Login para clientes o usuarios
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> request) {
        String username = request.get("email");
        String password = request.get("password");
        Map<String, Object> response = new HashMap<>();

        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );

            Client client = clientRepository.findByEmail(username).orElse(null);
            String identification = client != null ? client.getIdentification() : "N/A";
            User user = userRepository.findByUsername(username).orElseThrow();

            String token = jwtService.generateToken(username, identification, user.getRoles().stream()
                    .map(Role::getName).collect(Collectors.toList()));

            response.put("token", token);
            response.put("username", username);
            response.put("message", "Login exitoso ..");
        } catch (Exception e) {
            response.put("message", "Credenciales inválidas");
        }

        return response;
    }

    @PostMapping("/recover-password")
    public ResponseEntity<?> recoverPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");

        Optional<User> optionalUser = userRepository.findByUsername(email);
        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "No existe una cuenta asociada a ese correo."));
        }

        User user = optionalUser.get();

        // Generar contraseña temporal
        String tempPassword = UUID.randomUUID().toString().substring(0, 10);

        // Encriptar antes de guardar
        user.setPassword(passwordEncoder.encode(tempPassword));
        userRepository.save(user);

        // Asunto del correo
        String subject = "Recuperación de contraseña - VITANOVA";

        emailService.sendEmail(email, subject, tempPassword);

        return ResponseEntity.ok(Map.of("message", "Se ha enviado una nueva contraseña temporal a tu correo."));
    }
}
