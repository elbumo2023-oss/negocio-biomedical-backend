package com.example.negocio_backend.Repositories;

import com.example.negocio_backend.Entities.Client;
import com.example.negocio_backend.Entities.Invoices;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoices, Long> {
    List<Invoices> findByClientId(Long clientId);
    List<Invoices> findByStatus(String status);
    List<Invoices> findByClient(Client client);
}
