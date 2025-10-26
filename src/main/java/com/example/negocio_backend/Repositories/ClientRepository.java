package com.example.negocio_backend.Repositories;

import com.example.negocio_backend.Entities.Client;
import com.example.negocio_backend.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    boolean existsByEmail(String email);

    Optional<Client> findByIdentification(String identification);
    Optional<Client> findByEmail(String email);
    List<Client> findByNameContainingIgnoreCase(String name);
    List<Client> findByCity(String city);
    List<Client> findByCityAndCountry(String city, String country);
    List<Client> findByCountry(String country);
    Optional<Client> findByUser(User user);

}
