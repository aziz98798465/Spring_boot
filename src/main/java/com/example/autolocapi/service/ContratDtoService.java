package com.example.autolocapi.service;

import com.example.autolocapi.domain.Contrat;
import com.example.autolocapi.dto.*;
import com.example.autolocapi.mapper.ContratMapper;
import com.example.autolocapi.repository.ReservationRepository;
import com.example.autolocapi.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratDtoService {

    private final ContratService service;
    private final ContratMapper mapper;
    private final ReservationRepository reservationRepository;

    @Transactional(readOnly = true)
    public List<ContratResponseDto> getAll() {
        return mapper.toDtoList(service.getAll());
    }

    @Transactional(readOnly = true)
    public ContratResponseDto getById(Long id) {
        return mapper.toDto(requireEntity(id));
    }

    @Transactional
    public ContratResponseDto create(ContratRequestDto dto) {
        Contrat contrat = mapper.toEntity(dto);
        applyRelations(dto, contrat);
        return mapper.toDto(service.save(contrat));
    }

    @Transactional
    public ContratResponseDto update(Long id, ContratRequestDto dto) {
        Contrat contrat = requireEntity(id);
        mapper.updateEntity(dto, contrat);
        applyRelations(dto, contrat);
        return mapper.toDto(service.save(contrat));
    }

    @Transactional
    public void delete(Long id) {
        requireEntity(id);
        service.deleteById(id);
    }

    private Contrat requireEntity(Long id) {
        return service.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Contrat introuvable : " + id));
    }

    private void applyRelations(
            ContratRequestDto dto, Contrat contrat) {

        contrat.setReservation(
                reservationRepository.findById(dto.getIdReservation())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Reservation introuvable : "
                                                + dto.getIdReservation())));
    }
}