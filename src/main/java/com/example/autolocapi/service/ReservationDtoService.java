
package com.example.autolocapi.service;

import com.example.autolocapi.domain.Reservation;
import com.example.autolocapi.dto.ReservationRequestDto;
import com.example.autolocapi.dto.ReservationResponseDto;
import com.example.autolocapi.mapper.ReservationMapper;
import com.example.autolocapi.repository.ReservationRepository;
import com.example.autolocapi.repository.ClientRepository;
import com.example.autolocapi.repository.VehiculeRepository;
import com.example.autolocapi.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ReservationDtoService {

    private final ReservationService service;
    private final ReservationMapper mapper;
    private final ClientRepository clientRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ReservationRepository reservationRepository;

    // ================= CRUD =================

    @Transactional(readOnly = true)
    public List<ReservationResponseDto> getAll() {
        return mapper.toDtoList(service.getAll());
    }

    @Transactional(readOnly = true)
    public ReservationResponseDto getById(Long id) {
        return mapper.toDto(requireEntity(id));
    }

    @Transactional
    public ReservationResponseDto create(
            ReservationRequestDto dto) {

        Reservation reservation = mapper.toEntity(dto);
        applyRelations(dto, reservation);
        return mapper.toDto(service.save(reservation));
    }

    @Transactional
    public ReservationResponseDto update(
            Long id, ReservationRequestDto dto) {

        Reservation reservation = requireEntity(id);
        mapper.updateEntity(dto, reservation);
        applyRelations(dto, reservation);
        return mapper.toDto(service.save(reservation));
    }

    @Transactional
    public void delete(Long id) {
        requireEntity(id);
        service.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<ReservationResponseDto> getByClient(
            Long idClient) {

        return service.getAll().stream()
                .filter(reservation ->
                        reservation.getClient() != null
                                && Objects.equals(
                                reservation.getClient()
                                        .getIdClient(),
                                idClient))
                .map(mapper::toDto)
                .toList();
    }

    private Reservation requireEntity(Long id) {
        return service.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Reservation introuvable : " + id));
    }

    private void applyRelations(
            ReservationRequestDto dto,
            Reservation reservation) {

        if (dto.getDateFin().isBefore(dto.getDateDebut())) {
            throw new IllegalArgumentException(
                    "La date de fin doit suivre la date de debut");
        }

        reservation.setClient(
                clientRepository.findById(dto.getIdClient())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Client introuvable : "
                                                + dto.getIdClient())));

        reservation.setVehicule(
                vehiculeRepository.findById(dto.getIdVehicule())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Vehicule introuvable : "
                                                + dto.getIdVehicule())));
    }

    // ================= KEYWORDS =================

    // Scenario 14 : date de debut apres une date
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> rechercherDebutApres(
            LocalDate date) {

        return mapper.toDtoList(
                reservationRepository.findByDateDebutAfter(date));
    }

    // Scenario 15 : date de fin avant une date
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> rechercherFinAvant(
            LocalDate date) {

        return mapper.toDtoList(
                reservationRepository.findByDateFinBefore(date));
    }
}
