package com.example.autolocapi.service;

import com.example.autolocapi.domain.Paiement;
import com.example.autolocapi.dto.*;
import com.example.autolocapi.mapper.PaiementMapper;
import com.example.autolocapi.repository.ContratRepository;
import com.example.autolocapi.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementDtoService {

    private final PaiementService service;
    private final PaiementMapper mapper;
    private final ContratRepository contratRepository;

    @Transactional(readOnly = true)
    public List<PaiementResponseDto> getAll() {
        return mapper.toDtoList(service.getAll());
    }

    @Transactional(readOnly = true)
    public PaiementResponseDto getById(Long id) {
        return mapper.toDto(requireEntity(id));
    }

    @Transactional
    public PaiementResponseDto create(PaiementRequestDto dto) {
        Paiement paiement = mapper.toEntity(dto);
        applyRelations(dto, paiement);
        return mapper.toDto(service.save(paiement));
    }

    @Transactional
    public PaiementResponseDto update(
            Long id, PaiementRequestDto dto) {

        Paiement paiement = requireEntity(id);
        mapper.updateEntity(dto, paiement);
        applyRelations(dto, paiement);
        return mapper.toDto(service.save(paiement));
    }

    @Transactional
    public void delete(Long id) {
        requireEntity(id);
        service.deleteById(id);
    }

    private Paiement requireEntity(Long id) {
        return service.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Paiement introuvable : " + id));
    }

    private void applyRelations(
            PaiementRequestDto dto, Paiement paiement) {

        paiement.setContrat(
                contratRepository.findById(dto.getIdContrat())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Contrat introuvable : "
                                                + dto.getIdContrat())));
    }
}