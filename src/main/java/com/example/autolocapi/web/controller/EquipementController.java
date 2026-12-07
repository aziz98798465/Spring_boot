package com.example.autolocapi.web.controller;

import com.example.autolocapi.dto.*;
import com.example.autolocapi.service.EquipementDtoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final EquipementDtoService service;

    @GetMapping
    public List<EquipementResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public EquipementResponseDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementResponseDto create(
            @Valid @RequestBody EquipementRequestDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public EquipementResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody EquipementRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}