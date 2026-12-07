package com.example.autolocapi.web.controller;

import com.example.autolocapi.dto.*;
import com.example.autolocapi.service.PaiementDtoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final PaiementDtoService service;

    @GetMapping
    public List<PaiementResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public PaiementResponseDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaiementResponseDto create(
            @Valid @RequestBody PaiementRequestDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public PaiementResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody PaiementRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}