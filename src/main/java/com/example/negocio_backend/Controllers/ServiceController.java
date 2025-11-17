package com.example.negocio_backend.Controllers;

import com.example.negocio_backend.Entities.Service;
import com.example.negocio_backend.Services.Interfaces.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = {"http://localhost:80",
        "http://179.49.34.37:5173", "http://localhost:5173"})
public class ServiceController {
    @Autowired
    private ServiceService serviceService;

    @GetMapping
    public ResponseEntity<List<Service>> getAll() {
        return ResponseEntity.ok(serviceService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Service> getById(@PathVariable Long id) {
        return serviceService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/name/{name}")
    public ResponseEntity<List<Service>> getByName(@PathVariable String name) {
        List<Service> results = serviceService.findByNameContainingIgnoreCase(name);
        return results.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(results);
    }

    @GetMapping("/search/client/{clientId}")
    public ResponseEntity<List<Service>> getByClient(@PathVariable Long clientId) {
        List<Service> results = serviceService.findByClientId(clientId);
        return results.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(results);
    }

    @GetMapping("/search/cost/{min}/{max}")
    public ResponseEntity<List<Service>> getByCostRange(@PathVariable Double min, @PathVariable Double max) {
        List<Service> results = serviceService.findByCostBetween(min, max);
        return results.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(results);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Service> create(@RequestBody Service service) {
        Service saved = serviceService.save(service);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Service> update(@PathVariable Long id, @RequestBody Service service) {
        return serviceService.findById(id)
                .map(existing -> {
                    service.setId(id);
                    return ResponseEntity.ok(serviceService.save(service));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
