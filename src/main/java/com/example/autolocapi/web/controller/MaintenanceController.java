
package com.example.autolocapi.web.controller;

import com.example.autolocapi.dto.MaintenanceRequestDto;
import com.example.autolocapi.dto.MaintenanceResponseDto;
import com.example.autolocapi.service.MaintenanceDtoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
@RequiredArgsConstructor
public class MaintenanceController {

    private final MaintenanceDtoService service;

    // ================= CRUD =================

    @GetMapping
    public List<MaintenanceResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public MaintenanceResponseDto getById(
            @PathVariable Long id) {

        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceResponseDto create(
            @Valid @RequestBody MaintenanceRequestDto dto) {

        return service.create(dto);
    }

    @PutMapping("/{id}")
    public MaintenanceResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody MaintenanceRequestDto dto) {

        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // ================= KEYWORDS =================

    // Scenario 16
    @GetMapping("/recherche/fin-entre")
    public List<MaintenanceResponseDto> rechercherFinEntre(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate debut,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fin) {

        return service.rechercherFinEntre(debut, fin);
    }
}
