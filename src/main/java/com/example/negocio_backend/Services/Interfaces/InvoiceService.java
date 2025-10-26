package com.example.negocio_backend.Services.Interfaces;

import com.example.negocio_backend.DTOs.InvoiceRequest;
import com.example.negocio_backend.Entities.Invoices;

import java.util.List;
import java.util.Optional;

public interface InvoiceService {
    List<Invoices> findAll();
    Optional<Invoices> findById(Long id);
    Invoices save(Invoices invoice);
    void delete(Long id);
    List<Invoices> findByClientId(Long clientId);
    List<Invoices> findByStatus(String status);
    Invoices createInvoice(InvoiceRequest invoiceRequest);
}
