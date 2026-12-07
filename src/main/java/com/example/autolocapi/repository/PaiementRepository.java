package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaiementRepository
        extends JpaRepository<Paiement, Long> {
}