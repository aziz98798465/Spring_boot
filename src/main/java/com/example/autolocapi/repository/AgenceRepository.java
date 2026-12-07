package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Agence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgenceRepository
        extends JpaRepository<Agence, Long> {

    // Scenario 4
    List<Agence> findByVille(String ville);

    // Scenario 7
    List<Agence> findByNomEndingWith(String nom);
}