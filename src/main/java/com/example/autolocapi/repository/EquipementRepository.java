package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipementRepository
        extends JpaRepository<Equipement, Long> {
}