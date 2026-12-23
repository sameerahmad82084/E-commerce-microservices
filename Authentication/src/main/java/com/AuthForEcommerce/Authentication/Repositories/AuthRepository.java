package com.AuthForEcommerce.Authentication.Repositories;

import com.AuthForEcommerce.Authentication.Models.Session;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthRepository extends JpaRepository<Session,Long> {

    Optional<Session> findByTokenAndUser_id(String token,Long id);
}
