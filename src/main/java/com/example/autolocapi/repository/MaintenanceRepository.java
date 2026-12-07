package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MaintenanceRepository
        extends JpaRepository<Maintenance, Long> {

    // Scenario 16
    List<Maintenance> findByDateFinBetween(
            LocalDate debut, LocalDate fin);
}