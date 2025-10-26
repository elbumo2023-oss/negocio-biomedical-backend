package com.example.negocio_backend.Services.Implementations;

import com.example.negocio_backend.Entities.Client;
import com.example.negocio_backend.Repositories.ClientRepository;
import com.example.negocio_backend.Services.Interfaces.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientRepository clientRepository;


    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public Optional<Client> findById(Long id) {
        return clientRepository.findById(id);
    }

    @Override
    public boolean existsByIdentification(String identification) {
        return clientRepository.findByIdentification(identification).isPresent();
    }

    @Override
    public Client save(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void delete(Long id) {
        clientRepository.delete(clientRepository.findById(id).orElseThrow(()-> {
            throw new RuntimeException("No se pudo eliminar el cliente seleccionado");
        }));
    }

    @Override
    public Optional<Client> findByIdentification(String identification) {
        return clientRepository.findByIdentification(identification);
    }

}
