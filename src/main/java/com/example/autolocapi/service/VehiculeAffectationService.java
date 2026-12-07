
package com.example.autolocapi.service;

import com.example.autolocapi.domain.Agence;
import com.example.autolocapi.domain.Vehicule;
import com.example.autolocapi.domain.Equipement;

import com.example.autolocapi.repository.AgenceRepository;
import com.example.autolocapi.repository.VehiculeRepository;
import com.example.autolocapi.repository.EquipementRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
public class VehiculeAffectationService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    public VehiculeAffectationService(
            VehiculeRepository vehiculeRepository,
            AgenceRepository agenceRepository,
            EquipementRepository equipementRepository) {

        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }

    // 3. AFFECTER UN VEHICULE A UNE AGENCE
    @Transactional
    public Vehicule affecterVehicule(
            Long idVehicule,
            Long idAgence) {

        Vehicule vehicule = vehiculeRepository
                .findById(idVehicule)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Vehicule introuvable : " + idVehicule
                        )
                );

        Agence agence = agenceRepository
                .findById(idAgence)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Agence introuvable : " + idAgence
                        )
                );

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    // 4. AFFECTER UN EQUIPEMENT A UN VEHICULE
    @Transactional
    public Vehicule affecterEquipement(
            Long idVehicule,
            Long idEquipement) {

        Vehicule vehicule = vehiculeRepository
                .findById(idVehicule)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Vehicule introuvable : " + idVehicule
                        )
                );

        Equipement equipement = equipementRepository
                .findById(idEquipement)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Equipement introuvable : " + idEquipement
                        )
                );

        // Eviter les associations en double
        boolean existe = vehicule.getEquipements()
                .stream()
                .anyMatch(e ->
                        e.getIdEquipement().equals(idEquipement)
                );

        if (!existe) {
            vehicule.getEquipements().add(equipement);
        }

        return vehiculeRepository.save(vehicule);
    }

    // 5. DESAFFECTER UN EQUIPEMENT
    @Transactional
    public Vehicule desaffecterEquipement(
            Long idVehicule,
            Long idEquipement) {

        Vehicule vehicule = vehiculeRepository
                .findById(idVehicule)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Vehicule introuvable : " + idVehicule
                        )
                );

        Equipement equipement = equipementRepository
                .findById(idEquipement)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Equipement introuvable : " + idEquipement
                        )
                );

        // Retirer l'association par identifiant
        vehicule.getEquipements().removeIf(
                e -> e.getIdEquipement()
                        .equals(equipement.getIdEquipement())
        );

        return vehiculeRepository.save(vehicule);
    }
}
