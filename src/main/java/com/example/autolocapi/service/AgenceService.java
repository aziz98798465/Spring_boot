package com.example.autolocapi.service;

import com.example.autolocapi.domain.Agence;
import com.example.autolocapi.repository.AgenceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AgenceService {

    private final AgenceRepository repository;

    public AgenceService(AgenceRepository repository) {
        this.repository = repository;
    }

    public List<Agence> getAll() {
        return repository.findAll();
    }

    public Optional<Agence> getById(Long id) {
        return repository.findById(id);
    }

    public Agence save(Agence agence) {
        return repository.save(agence);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }
}