
package com.example.autolocapi.service;

import com.example.autolocapi.domain.Vehicule;
import com.example.autolocapi.domain.CategorieVehicule;
import com.example.autolocapi.domain.StatutVehicule;
import com.example.autolocapi.dto.VehiculeRequestDto;
import com.example.autolocapi.dto.VehiculeResponseDto;
import com.example.autolocapi.mapper.VehiculeMapper;
import com.example.autolocapi.repository.AgenceRepository;
import com.example.autolocapi.repository.VehiculeRepository;
import com.example.autolocapi.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeDtoService {

    private final VehiculeService service;
    private final VehiculeMapper mapper;
    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    // ================= CRUD =================

    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> getAll() {
        return mapper.toDtoList(service.getAll());
    }

    @Transactional(readOnly = true)
    public VehiculeResponseDto getById(Long id) {
        return mapper.toDto(requireEntity(id));
    }

    @Transactional
    public VehiculeResponseDto create(VehiculeRequestDto dto) {
        Vehicule vehicule = mapper.toEntity(dto);
        applyRelations(dto, vehicule);
        return mapper.toDto(service.save(vehicule));
    }

    @Transactional
    public VehiculeResponseDto update(Long id,
                                      VehiculeRequestDto dto) {
        Vehicule vehicule = requireEntity(id);
        mapper.updateEntity(dto, vehicule);
        applyRelations(dto, vehicule);
        return mapper.toDto(service.save(vehicule));
    }

    @Transactional
    public void delete(Long id) {
        requireEntity(id);
        service.deleteById(id);
    }

    @Transactional(readOnly = true)
    public long count() {
        return service.count();
    }

    private Vehicule requireEntity(Long id) {
        return service.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vehicule introuvable : " + id));
    }

    private void applyRelations(VehiculeRequestDto dto,
                                Vehicule vehicule) {

        if (dto.getIdAgence() == null) {
            vehicule.setAgence(null);
        } else {
            vehicule.setAgence(
                    agenceRepository.findById(dto.getIdAgence())
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Agence introuvable : "
                                                    + dto.getIdAgence())));
        }
    }

    // ================= KEYWORDS =================

    // Scenario 1 : recherche par marque
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherParMarque(
            String marque) {

        return mapper.toDtoList(
                vehiculeRepository.findByMarque(marque));
    }

    // Scenario 2 : recherche par categorie
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherParCategorie(
            CategorieVehicule categorie) {

        return mapper.toDtoList(
                vehiculeRepository.findByCategorie(categorie));
    }

    // Scenario 3 : vehicules disponibles
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherDisponibles() {

        return mapper.toDtoList(
                vehiculeRepository.findByStatut(
                        StatutVehicule.DISPONIBLE));
    }

    // Scenario 5 : marque contenant une chaine
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherMarqueContient(
            String marque) {

        return mapper.toDtoList(
                vehiculeRepository.findByMarqueContaining(marque));
    }

    // Scenario 6 : modele commencant par une chaine
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherModeleCommence(
            String modele) {

        return mapper.toDtoList(
                vehiculeRepository.findByModeleStartingWith(modele));
    }

    // Scenario 8 : tarif superieur a 100 DT
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherTarifSuperieur(
            BigDecimal tarif) {

        return mapper.toDtoList(
                vehiculeRepository
                        .findByTarifJournalierGreaterThan(tarif));
    }

    // Scenario 9 : tarif inferieur a 50 DT
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherTarifInferieur(
            BigDecimal tarif) {

        return mapper.toDtoList(
                vehiculeRepository
                        .findByTarifJournalierLessThan(tarif));
    }

    // Scenario 10 : tarif superieur ou egal a 80 DT
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherTarifMinimum(
            BigDecimal tarif) {

        return mapper.toDtoList(
                vehiculeRepository
                        .findByTarifJournalierGreaterThanEqual(tarif));
    }

    // Scenario 11 : marque ET disponibilite
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherMarqueDisponible(
            String marque) {

        return mapper.toDtoList(
                vehiculeRepository.findByMarqueAndStatut(
                        marque, StatutVehicule.DISPONIBLE));
    }

    // Scenario 12 : SUV OU BERLINE
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherSuvOuBerline() {

        return mapper.toDtoList(
                vehiculeRepository.findByCategorieOrCategorie(
                        CategorieVehicule.SUV,
                        CategorieVehicule.BERLINE));
    }

    // Scenario 13 : marque ET tarif inferieur a 100 DT
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> rechercherMarqueEtTarif(
            String marque, BigDecimal tarif) {

        return mapper.toDtoList(
                vehiculeRepository
                        .findByMarqueAndTarifJournalierLessThan(
                                marque, tarif));
    }

    // Scenario 17 : disponibles tries par tarif croissant
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> disponiblesTarifCroissant() {

        return mapper.toDtoList(
                vehiculeRepository
                        .findByStatutOrderByTarifJournalierAsc(
                                StatutVehicule.DISPONIBLE));
    }

    // Scenario 18 : tarif decroissant
    @Transactional(readOnly = true)
    public List<VehiculeResponseDto> tarifDecroissant() {

        return mapper.toDtoList(
                vehiculeRepository
                        .findAllByOrderByTarifJournalierDesc());
    }
}
