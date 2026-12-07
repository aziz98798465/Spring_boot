package com.example.autolocapi.service;

import com.example.autolocapi.domain.Employe;
import com.example.autolocapi.dto.*;
import com.example.autolocapi.mapper.EmployeMapper;
import com.example.autolocapi.repository.AgenceRepository;
import com.example.autolocapi.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeDtoService {

    private final EmployeService service;
    private final EmployeMapper mapper;
    private final AgenceRepository agenceRepository;

    @Transactional(readOnly = true)
    public List<EmployeResponseDto> getAll() {
        return mapper.toDtoList(service.getAll());
    }

    @Transactional(readOnly = true)
    public EmployeResponseDto getById(Long id) {
        return mapper.toDto(requireEntity(id));
    }

    @Transactional
    public EmployeResponseDto create(EmployeRequestDto dto) {
        Employe employe = mapper.toEntity(dto);
        applyRelations(dto, employe);
        return mapper.toDto(service.save(employe));
    }

    @Transactional
    public EmployeResponseDto update(Long id, EmployeRequestDto dto) {
        Employe employe = requireEntity(id);
        mapper.updateEntity(dto, employe);
        applyRelations(dto, employe);
        return mapper.toDto(service.save(employe));
    }

    @Transactional
    public void delete(Long id) {
        requireEntity(id);
        service.deleteById(id);
    }

    private Employe requireEntity(Long id) {
        return service.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employe introuvable : " + id));
    }

    private void applyRelations(EmployeRequestDto dto,
                                Employe employe) {

        if (dto.getIdAgence() == null) {
            employe.setAgence(null);
        } else {
            employe.setAgence(
                    agenceRepository.findById(dto.getIdAgence())
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Agence introuvable : "
                                                    + dto.getIdAgence())));
        }
    }
}