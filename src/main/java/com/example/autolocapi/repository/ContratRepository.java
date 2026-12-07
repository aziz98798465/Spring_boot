package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContratRepository
        extends JpaRepository<Contrat, Long> {
}