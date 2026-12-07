package com.example.autolocapi.service;

import com.example.autolocapi.domain.Paiement;
import com.example.autolocapi.repository.PaiementRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaiementService {

    private final PaiementRepository repository;

    public PaiementService(PaiementRepository repository) {
        this.repository = repository;
    }

    public List<Paiement> getAll() {
        return repository.findAll();
    }

    public Optional<Paiement> getById(Long id) {
        return repository.findById(id);
    }

    public Paiement save(Paiement paiement) {
        return repository.save(paiement);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }
}