package com.example.negocio_backend.Controllers;

import com.example.negocio_backend.DTOs.InvoiceRequest;
import com.example.negocio_backend.Entities.Client;
import com.example.negocio_backend.Entities.Invoices;
import com.example.negocio_backend.Entities.User;
import com.example.negocio_backend.Repositories.ClientRepository;
import com.example.negocio_backend.Repositories.InvoiceRepository;
import com.example.negocio_backend.Repositories.UserRepository;
import com.example.negocio_backend.Services.Interfaces.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin(origins = {"http://localhost:80",
        "http://179.49.34.37:5173", "http://localhost:5173"})
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private InvoiceRepository invoiceRepository;

    @GetMapping
    public ResponseEntity<List<Invoices>> getAll() {
        return ResponseEntity.ok(invoiceService.findAll());
    }

    @GetMapping("/my")
    public ResponseEntity<List<Invoices>> getMyInvoices(Authentication authentication) {
        String email = authentication.getName();

        User user = userRepository.findByUsername(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Client client = clientRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        List<Invoices> invoices = invoiceRepository.findByClient(client);

        return ResponseEntity.ok(invoices);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Invoices> getById(@PathVariable Long id) {
        return invoiceService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/client/{clientId}")
    public ResponseEntity<List<Invoices>> getByClient(@PathVariable Long clientId) {
        List<Invoices> results = invoiceService.findByClientId(clientId);
        return results.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(results);
    }

    @GetMapping("/search/status/{status}")
    public ResponseEntity<List<Invoices>> getByStatus(@PathVariable String status) {
        List<Invoices> results = invoiceService.findByStatus(status);
        return results.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(results);
    }

    @PostMapping
    public ResponseEntity<Invoices> create(@RequestBody InvoiceRequest invoice) {
        Invoices saved = invoiceService.createInvoice(invoice);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Invoices> update(@PathVariable Long id, @RequestBody Invoices invoice) {
        return invoiceService.findById(id)
                .map(existing -> {
                    invoice.setId(id);
                    return ResponseEntity.ok(invoiceService.save(invoice));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        invoiceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}