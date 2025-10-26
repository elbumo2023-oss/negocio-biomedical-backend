package com.example.negocio_backend.Services.Implementations;

import com.example.negocio_backend.DTOs.InvoiceRequest;
import com.example.negocio_backend.Entities.Client;
import com.example.negocio_backend.Entities.Invoices;
import com.example.negocio_backend.Entities.Product;
import com.example.negocio_backend.Repositories.ClientRepository;
import com.example.negocio_backend.Repositories.InvoiceRepository;
import com.example.negocio_backend.Repositories.ProductRepository;
import com.example.negocio_backend.Repositories.ServiceRepository;
import com.example.negocio_backend.Services.Interfaces.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ServiceRepository serviceRepository;

    @Override
    public List<Invoices> findAll() {
        return invoiceRepository.findAll();
    }

    @Override
    public Optional<Invoices> findById(Long id) {
        return invoiceRepository.findById(id);
    }

    @Override
    public Invoices save(Invoices invoice) {
        return invoiceRepository.save(invoice);
    }

    @Override
    public void delete(Long id) {
        invoiceRepository.deleteAll(invoiceRepository.findByClientId(id));
        invoiceRepository.delete(invoiceRepository.findById(id).orElseThrow(()->{
            throw new RuntimeException("No se pudo eliminar la factura deseada");
        }));
    }

    @Override
    public List<Invoices> findByClientId(Long clientId) {
        return invoiceRepository.findByClientId(clientId);
    }

    @Override
    public List<Invoices> findByStatus(String status) {
        return invoiceRepository.findByStatus(status);
    }

    @Override
    public Invoices createInvoice(InvoiceRequest request) {
        Invoices invoice = new Invoices();

        invoice.setTotal(request.getTotal());
        invoice.setStatus(request.getStatus());
        invoice.setDate(LocalDate.now());


        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        invoice.setClient(client);

        List<com.example.negocio_backend.Entities.Service> services = serviceRepository.findAllById(request.getServiceIds());
        invoice.setServices(services);

        List<Product> products = productRepository.findAllById(request.getProductIds());
        invoice.setProducts(products);

        return invoiceRepository.save(invoice);
    }
}
