package com.example.autolocapi.service;

import com.example.autolocapi.domain.Contrat;
import com.example.autolocapi.repository.ContratRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContratService {

    private final ContratRepository repository;

    public ContratService(ContratRepository repository) {
        this.repository = repository;
    }

    public List<Contrat> getAll() {
        return repository.findAll();
    }

    public Optional<Contrat> getById(Long id) {
        return repository.findById(id);
    }

    public Contrat save(Contrat contrat) {
        return repository.save(contrat);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }
}