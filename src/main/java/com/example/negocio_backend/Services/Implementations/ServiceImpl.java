package com.example.negocio_backend.Services.Implementations;

import com.example.negocio_backend.Repositories.ServiceRepository;
import com.example.negocio_backend.Services.Interfaces.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceImpl implements ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    @Override
    public List<com.example.negocio_backend.Entities.Service> findAll() {
        return serviceRepository.findAll();
    }

    @Override
    public Optional<com.example.negocio_backend.Entities.Service> findById(Long id) {
        return serviceRepository.findById(id);
    }

    @Override
    public com.example.negocio_backend.Entities.Service save(com.example.negocio_backend.Entities.Service service) {
        return serviceRepository.save(service);
    }

    @Override
    public void delete(Long id) {
        serviceRepository.delete(serviceRepository.findById(id).orElseThrow(()->{
            throw new RuntimeException("No se pudo eliminar el servicio seleccionado");
        }));
    }

    @Override
    public List<com.example.negocio_backend.Entities.Service> findByNameContainingIgnoreCase(String name) {
        return serviceRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<com.example.negocio_backend.Entities.Service> findByClientId(Long clientId) {
        return serviceRepository.findByClientId(clientId);
    }

    @Override
    public List<com.example.negocio_backend.Entities.Service> findByCostBetween(Double min, Double max) {
        return serviceRepository.findByCostBetween(min, max);
    }
}
