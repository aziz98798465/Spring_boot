package com.example.autolocapi.service;

import com.example.autolocapi.domain.Employe;
import com.example.autolocapi.repository.EmployeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeService {

    private final EmployeRepository repository;

    public EmployeService(EmployeRepository repository) {
        this.repository = repository;
    }

    public List<Employe> getAll() {
        return repository.findAll();
    }

    public Optional<Employe> getById(Long id) {
        return repository.findById(id);
    }

    public Employe save(Employe employe) {
        return repository.save(employe);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }
}