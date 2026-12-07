
package com.example.autolocapi.service;

import com.example.autolocapi.domain.Maintenance;
import com.example.autolocapi.dto.MaintenanceRequestDto;
import com.example.autolocapi.dto.MaintenanceResponseDto;
import com.example.autolocapi.mapper.MaintenanceMapper;
import com.example.autolocapi.repository.MaintenanceRepository;
import com.example.autolocapi.repository.VehiculeRepository;
import com.example.autolocapi.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceDtoService {

    private static final String DATE_INVALIDE =
            "La date de fin doit suivre la date de debut";

    private final MaintenanceService service;
    private final MaintenanceMapper mapper;
    private final VehiculeRepository vehiculeRepository;
    private final MaintenanceRepository maintenanceRepository;

    // ================= CRUD =================

    @Transactional(readOnly = true)
    public List<MaintenanceResponseDto> getAll() {
        return mapper.toDtoList(service.getAll());
    }

    @Transactional(readOnly = true)
    public MaintenanceResponseDto getById(Long id) {
        return mapper.toDto(requireEntity(id));
    }

    @Transactional
    public MaintenanceResponseDto create(
            MaintenanceRequestDto dto) {

        Maintenance maintenance = mapper.toEntity(dto);
        applyRelations(dto, maintenance);
        return mapper.toDto(service.save(maintenance));
    }

    @Transactional
    public MaintenanceResponseDto update(
            Long id, MaintenanceRequestDto dto) {

        Maintenance maintenance = requireEntity(id);
        mapper.updateEntity(dto, maintenance);
        applyRelations(dto, maintenance);
        return mapper.toDto(service.save(maintenance));
    }

    @Transactional
    public void delete(Long id) {
        requireEntity(id);
        service.deleteById(id);
    }

    private Maintenance requireEntity(Long id) {
        return service.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Maintenance introuvable : " + id));
    }

    private void applyRelations(
            MaintenanceRequestDto dto,
            Maintenance maintenance) {

        if (dto.getDateFin() != null
                && dto.getDateFin().isBefore(dto.getDateDebut())) {

            throw new IllegalArgumentException(DATE_INVALIDE);
        }

        maintenance.setVehicule(
                vehiculeRepository.findById(dto.getIdVehicule())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Vehicule introuvable : "
                                                + dto.getIdVehicule())));
    }

    // ================= KEYWORDS =================

    // Scenario 16 : date de fin entre deux dates
    @Transactional(readOnly = true)
    public List<MaintenanceResponseDto> rechercherFinEntre(
            LocalDate debut, LocalDate fin) {

        if (fin.isBefore(debut)) {
            throw new IllegalArgumentException(DATE_INVALIDE);
        }

        return mapper.toDtoList(
                maintenanceRepository.findByDateFinBetween(
                        debut, fin));
    }
}
