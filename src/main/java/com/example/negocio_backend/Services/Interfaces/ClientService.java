package com.example.negocio_backend.Services.Interfaces;

import com.example.negocio_backend.Entities.Client;

import java.util.List;
import java.util.Optional;

public interface ClientService {
    List<Client> findAll();
    Optional<Client> findById(Long id);
    boolean existsByIdentification(String identification);
    Client save(Client client);
    void delete(Long id);
    Optional<Client> findByIdentification(String identification);
}
