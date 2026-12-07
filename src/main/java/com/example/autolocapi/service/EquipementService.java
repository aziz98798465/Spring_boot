package com.example.autolocapi.service;

import com.example.autolocapi.domain.Equipement;
import com.example.autolocapi.repository.EquipementRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipementService {

    private final EquipementRepository repository;

    public EquipementService(EquipementRepository repository) {
        this.repository = repository;
    }

    public List<Equipement> getAll() {
        return repository.findAll();
    }

    public Optional<Equipement> getById(Long id) {
        return repository.findById(id);
    }

    public Equipement save(Equipement equipement) {
        return repository.save(equipement);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }
}