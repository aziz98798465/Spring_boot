package com.example.autolocapi.service;

import com.example.autolocapi.domain.Client;
import com.example.autolocapi.dto.*;
import com.example.autolocapi.mapper.ClientMapper;
import com.example.autolocapi.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientDtoService {

    private final ClientService service;
    private final ClientMapper mapper;

    @Transactional(readOnly = true)
    public List<ClientResponseDto> getAll() {
        return mapper.toDtoList(service.getAll());
    }

    @Transactional(readOnly = true)
    public ClientResponseDto getById(Long id) {
        return mapper.toDto(requireEntity(id));
    }

    @Transactional
    public ClientResponseDto create(ClientRequestDto dto) {
        Client client = mapper.toEntity(dto);
        return mapper.toDto(service.save(client));
    }

    @Transactional
    public ClientResponseDto update(Long id, ClientRequestDto dto) {
        Client client = requireEntity(id);
        mapper.updateEntity(dto, client);
        return mapper.toDto(service.save(client));
    }

    @Transactional
    public void delete(Long id) {
        requireEntity(id);
        service.deleteById(id);
    }

    private Client requireEntity(Long id) {
        return service.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Client introuvable : " + id));
    }
}