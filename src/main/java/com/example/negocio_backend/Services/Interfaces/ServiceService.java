package com.example.negocio_backend.Services.Interfaces;

import com.example.negocio_backend.Entities.Service;

import java.util.*;

public interface ServiceService {
    List<Service> findAll();
    Optional<Service> findById(Long id);
    Service save(Service service);
    void delete(Long id);
    List<Service> findByNameContainingIgnoreCase(String name);
    List<Service> findByClientId(Long clientId);
    List<Service> findByCostBetween(Double min, Double max);
}
