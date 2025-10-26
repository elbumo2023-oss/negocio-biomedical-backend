package com.example.negocio_backend.Repositories;

import com.example.negocio_backend.Entities.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {
    // Búsquedas adicionales
    List<Service> findByNameContainingIgnoreCase(String name);
    List<Service> findByClientId(Long clientId);
    List<Service> findByCostBetween(Double min, Double max);
}
