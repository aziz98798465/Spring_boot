package com.example.autolocapi.web.controller;

import com.example.autolocapi.dto.*;
import com.example.autolocapi.service.ContratDtoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
public class ContratController {

    private final ContratDtoService service;

    @GetMapping
    public List<ContratResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ContratResponseDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratResponseDto create(
            @Valid @RequestBody ContratRequestDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public ContratResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody ContratRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}