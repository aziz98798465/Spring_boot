package com.example.autolocapi.web.controller;

import com.example.autolocapi.dto.*;
import com.example.autolocapi.service.EmployeDtoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final EmployeDtoService service;

    @GetMapping
    public List<EmployeResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public EmployeResponseDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeResponseDto create(
            @Valid @RequestBody EmployeRequestDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public EmployeResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}