package com.example.negocio_backend.Controllers;

import com.example.negocio_backend.Entities.Client;
import com.example.negocio_backend.Entities.User;
import com.example.negocio_backend.Repositories.ClientRepository;
import com.example.negocio_backend.Repositories.UserRepository;
import com.example.negocio_backend.Services.Interfaces.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = {"http://localhost:80",
        "http://179.49.34.37:5173"})
public class ClientController {

    @Autowired
    private ClientService clientService;
    @Autowired
    private UserRepository userRepository;

    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok(clientService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> getById(@PathVariable Long id){
        return clientService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/identification/{identification}")
    public ResponseEntity<?> getByIdentification(@PathVariable String identification){
        return clientService.findByIdentification(identification)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Client client){
        if(clientService.existsByIdentification(client.getIdentification())){
            return ResponseEntity.badRequest().build();
        }
        Client saved = clientService.save(client);
        return ResponseEntity.ok(saved);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Client> update(@PathVariable Long id, @RequestBody Client client) {
        return clientService.findById(id)
                .map(existing -> {
                    // 👇 aquí actualizamos solo lo que llega en el JSON
                    if (client.getName() != null) existing.setName(client.getName());
                    if (client.getLastName() != null) existing.setLastName(client.getLastName());
                    if (client.getIdentification() != null) existing.setIdentification(client.getIdentification());
                    if (client.getEmail() != null) existing.setEmail(client.getEmail());
                    if (client.getPhone() != null) existing.setPhone(client.getPhone());
                    if (client.getAddress() != null) existing.setAddress(client.getAddress());
                    if (client.getCity() != null) existing.setCity(client.getCity());
                    if (client.getCountry() != null) existing.setCountry(client.getCountry());

                    if (existing.getUser() != null && client.getUser() != null) {
                        User user = existing.getUser();
                        user.setUsername(client.getUser().getUsername());
                        userRepository.save(user);
                    }

                    Client updatedClient = clientService.save(existing);
                    return ResponseEntity.ok(updatedClient);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        clientService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
