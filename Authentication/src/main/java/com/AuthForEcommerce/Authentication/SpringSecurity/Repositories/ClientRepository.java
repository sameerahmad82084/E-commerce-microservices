package com.AuthForEcommerce.Authentication.SpringSecurity.Repositories;

import com.AuthForEcommerce.Authentication.SpringSecurity.Models.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client,String> {
    Optional<Client> findByClientId(String clientId);
}
