

package com.example.autolocapi.service;

import com.example.autolocapi.domain.Agence;
import com.example.autolocapi.domain.Employe;
import com.example.autolocapi.repository.AgenceRepository;
import com.example.autolocapi.repository.EmployeRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
public class EmployeAffectationService {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;

    public EmployeAffectationService(
            EmployeRepository employeRepository,
            AgenceRepository agenceRepository) {

        this.employeRepository = employeRepository;
        this.agenceRepository = agenceRepository;
    }

    // 1. DESAFFECTER UN EMPLOYE
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {

        Employe employe = employeRepository
                .findById(idEmploye)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Employe introuvable : " + idEmploye
                        )
                );

        // Retirer l'agence de l'employe
        employe.setAgence(null);

        // Enregistrer la modification
        return employeRepository.save(employe);
    }

    // 2. AFFECTER UN EMPLOYE
    @Transactional
    public Employe affecterEmploye(
            Long idEmploye,
            Long idAgence) {

        Employe employe = employeRepository
                .findById(idEmploye)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Employe introuvable : " + idEmploye
                        )
                );

        Agence agence = agenceRepository
                .findById(idAgence)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Agence introuvable : " + idAgence
                        )
                );

        // Le TP impose une desaffectation avant transfert
        if (employe.getAgence() != null) {
            throw new IllegalStateException(
                    "Desaffectez d'abord l'employe"
            );
        }

        // Affecter la nouvelle agence
        employe.setAgence(agence);

        // Enregistrer l'employe
        return employeRepository.save(employe);
    }
}
