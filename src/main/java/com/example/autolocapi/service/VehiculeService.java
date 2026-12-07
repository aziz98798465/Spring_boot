
package com.example.autolocapi.service;

import com.example.autolocapi.domain.Vehicule;
import com.example.autolocapi.repository.VehiculeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculeService {

    private final VehiculeRepository repository;
    private final VehiculeValidator validator;
    private final JournalisationService journalisationService;

    // Injection des dépendances par Spring
    public VehiculeService(
            VehiculeRepository repository,
            VehiculeValidator validator,
            JournalisationService journalisationService) {

        this.repository = repository;
        this.validator = validator;
        this.journalisationService = journalisationService;
    }

    // 1. Consulter tous les véhicules
    public List<Vehicule> getAll() {
        return repository.findAll();
    }

    // 2. Consulter un véhicule par ID
    public Optional<Vehicule> getById(Long id) {
        return repository.findById(id);
    }

    // 3. Ajouter ou modifier un véhicule
    public Vehicule save(Vehicule vehicule) {

        // Validation métier : SRP
        validator.valider(vehicule);

        // Enregistrement avec Spring Data JPA
        Vehicule vehiculeEnregistre =
                repository.save(vehicule);

        // Journalisation : SRP
        journalisationService.journaliser(
                "Vehicule enregistre avec succes : "
                        + vehiculeEnregistre.getIdVehicule()
        );

        return vehiculeEnregistre;
    }

    // 4. Méthode ajouter demandée dans le TP
    public Vehicule ajouter(Vehicule vehicule) {
        return save(vehicule);
    }

    // 5. Supprimer un véhicule
    public void deleteById(Long id) {

        repository.deleteById(id);

        journalisationService.journaliser(
                "Vehicule supprime avec ID : " + id
        );
    }

    // 6. Compter les véhicules
    public long count() {
        return repository.count();
    }
}
