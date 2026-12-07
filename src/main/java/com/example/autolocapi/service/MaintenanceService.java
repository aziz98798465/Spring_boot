package com.example.autolocapi.service;

import com.example.autolocapi.domain.Maintenance;
import com.example.autolocapi.repository.MaintenanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MaintenanceService {

    private final MaintenanceRepository repository;

    public MaintenanceService(MaintenanceRepository repository) {
        this.repository = repository;
    }

    public List<Maintenance> getAll() {
        return repository.findAll();
    }

    public Optional<Maintenance> getById(Long id) {
        return repository.findById(id);
    }

    public Maintenance save(Maintenance maintenance) {
        return repository.save(maintenance);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }
}