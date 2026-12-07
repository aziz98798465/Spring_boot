
package com.example.autolocapi.web.controller;

import com.example.autolocapi.dto.AgenceRequestDto;
import com.example.autolocapi.dto.AgenceResponseDto;
import com.example.autolocapi.service.AgenceDtoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final AgenceDtoService service;

    // ================= CRUD =================

    @GetMapping
    public List<AgenceResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public AgenceResponseDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceResponseDto create(
            @Valid @RequestBody AgenceRequestDto dto) {

        return service.create(dto);
    }

    @PutMapping("/{id}")
    public AgenceResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody AgenceRequestDto dto) {

        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // ================= KEYWORDS =================

    // Scenario 4
    @GetMapping("/recherche/ville")
    public List<AgenceResponseDto> rechercherParVille(
            @RequestParam String ville) {

        return service.rechercherParVille(ville);
    }

    // Scenario 7
    @GetMapping("/recherche/nom-termine")
    public List<AgenceResponseDto> rechercherNomTermine(
            @RequestParam String nom) {

        return service.rechercherNomTermine(nom);
    }
}
