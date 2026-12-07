package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Employe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeRepository
        extends JpaRepository<Employe, Long> {
}