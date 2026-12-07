package com.example.autolocapi.service;

import com.example.autolocapi.domain.Equipement;
import com.example.autolocapi.dto.*;
import com.example.autolocapi.mapper.EquipementMapper;
import com.example.autolocapi.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementDtoService {

    private final EquipementService service;
    private final EquipementMapper mapper;

    @Transactional(readOnly = true)
    public List<EquipementResponseDto> getAll() {
        return mapper.toDtoList(service.getAll());
    }

    @Transactional(readOnly = true)
    public EquipementResponseDto getById(Long id) {
        return mapper.toDto(requireEntity(id));
    }

    @Transactional
    public EquipementResponseDto create(EquipementRequestDto dto) {
        Equipement equipement = mapper.toEntity(dto);
        return mapper.toDto(service.save(equipement));
    }

    @Transactional
    public EquipementResponseDto update(
            Long id, EquipementRequestDto dto) {

        Equipement equipement = requireEntity(id);
        mapper.updateEntity(dto, equipement);
        return mapper.toDto(service.save(equipement));
    }

    @Transactional
    public void delete(Long id) {
        requireEntity(id);
        service.deleteById(id);
    }

    private Equipement requireEntity(Long id) {
        return service.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Equipement introuvable : " + id));
    }
}