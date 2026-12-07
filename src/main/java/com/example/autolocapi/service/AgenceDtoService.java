
package com.example.autolocapi.service;

import com.example.autolocapi.domain.Agence;
import com.example.autolocapi.dto.AgenceRequestDto;
import com.example.autolocapi.dto.AgenceResponseDto;
import com.example.autolocapi.mapper.AgenceMapper;
import com.example.autolocapi.repository.AgenceRepository;
import com.example.autolocapi.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceDtoService {

    private final AgenceService service;
    private final AgenceMapper mapper;
    private final AgenceRepository agenceRepository;

    // ================= CRUD =================

    @Transactional(readOnly = true)
    public List<AgenceResponseDto> getAll() {
        return mapper.toDtoList(service.getAll());
    }

    @Transactional(readOnly = true)
    public AgenceResponseDto getById(Long id) {
        return mapper.toDto(requireEntity(id));
    }

    @Transactional
    public AgenceResponseDto create(AgenceRequestDto dto) {
        Agence agence = mapper.toEntity(dto);
        return mapper.toDto(service.save(agence));
    }

    @Transactional
    public AgenceResponseDto update(Long id,
                                    AgenceRequestDto dto) {

        Agence agence = requireEntity(id);
        mapper.updateEntity(dto, agence);
        return mapper.toDto(service.save(agence));
    }

    @Transactional
    public void delete(Long id) {
        requireEntity(id);
        service.deleteById(id);
    }

    private Agence requireEntity(Long id) {
        return service.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Agence introuvable : " + id));
    }

    // ================= KEYWORDS =================

    // Scenario 4 : recherche par ville
    @Transactional(readOnly = true)
    public List<AgenceResponseDto> rechercherParVille(
            String ville) {

        return mapper.toDtoList(
                agenceRepository.findByVille(ville));
    }

    // Scenario 7 : nom se terminant par une chaine
    @Transactional(readOnly = true)
    public List<AgenceResponseDto> rechercherNomTermine(
            String nom) {

        return mapper.toDtoList(
                agenceRepository.findByNomEndingWith(nom));
    }
}
