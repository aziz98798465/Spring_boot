package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository
        extends JpaRepository<Client, Long> {
}