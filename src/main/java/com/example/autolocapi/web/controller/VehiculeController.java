
package com.example.autolocapi.web.controller;

import com.example.autolocapi.domain.CategorieVehicule;
import com.example.autolocapi.dto.VehiculeRequestDto;
import com.example.autolocapi.dto.VehiculeResponseDto;
import com.example.autolocapi.service.VehiculeDtoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final VehiculeDtoService service;

    // ================= CRUD =================

    @GetMapping
    public List<VehiculeResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public VehiculeResponseDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeResponseDto create(
            @Valid @RequestBody VehiculeRequestDto dto) {

        return service.create(dto);
    }

    @PutMapping("/{id}")
    public VehiculeResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody VehiculeRequestDto dto) {

        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/count")
    public long count() {
        return service.count();
    }

    // ================= KEYWORDS =================

    // Scenario 1
    @GetMapping("/recherche/marque")
    public List<VehiculeResponseDto> rechercherParMarque(
            @RequestParam String marque) {

        return service.rechercherParMarque(marque);
    }

    // Scenario 2
    @GetMapping("/recherche/categorie")
    public List<VehiculeResponseDto> rechercherParCategorie(
            @RequestParam CategorieVehicule categorie) {

        return service.rechercherParCategorie(categorie);
    }

    // Scenario 3
    @GetMapping("/recherche/disponibles")
    public List<VehiculeResponseDto> rechercherDisponibles() {

        return service.rechercherDisponibles();
    }

    // Scenario 5
    @GetMapping("/recherche/marque-contient")
    public List<VehiculeResponseDto> rechercherMarqueContient(
            @RequestParam String marque) {

        return service.rechercherMarqueContient(marque);
    }

    // Scenario 6
    @GetMapping("/recherche/modele-commence")
    public List<VehiculeResponseDto> rechercherModeleCommence(
            @RequestParam String modele) {

        return service.rechercherModeleCommence(modele);
    }

    // Scenario 8
    @GetMapping("/recherche/tarif-superieur")
    public List<VehiculeResponseDto> rechercherTarifSuperieur(
            @RequestParam(defaultValue = "100")
            BigDecimal tarif) {

        return service.rechercherTarifSuperieur(tarif);
    }

    // Scenario 9
    @GetMapping("/recherche/tarif-inferieur")
    public List<VehiculeResponseDto> rechercherTarifInferieur(
            @RequestParam(defaultValue = "50")
            BigDecimal tarif) {

        return service.rechercherTarifInferieur(tarif);
    }

    // Scenario 10
    @GetMapping("/recherche/tarif-minimum")
    public List<VehiculeResponseDto> rechercherTarifMinimum(
            @RequestParam(defaultValue = "80")
            BigDecimal tarif) {

        return service.rechercherTarifMinimum(tarif);
    }

    // Scenario 11
    @GetMapping("/recherche/marque-disponible")
    public List<VehiculeResponseDto> rechercherMarqueDisponible(
            @RequestParam String marque) {

        return service.rechercherMarqueDisponible(marque);
    }

    // Scenario 12
    @GetMapping("/recherche/suv-ou-berline")
    public List<VehiculeResponseDto> rechercherSuvOuBerline() {

        return service.rechercherSuvOuBerline();
    }

    // Scenario 13
    @GetMapping("/recherche/marque-tarif")
    public List<VehiculeResponseDto> rechercherMarqueEtTarif(
            @RequestParam String marque,
            @RequestParam(defaultValue = "100")
            BigDecimal tarif) {

        return service.rechercherMarqueEtTarif(marque, tarif);
    }

    // Scenario 17
    @GetMapping("/tri/disponibles-tarif-croissant")
    public List<VehiculeResponseDto> disponiblesTarifCroissant() {

        return service.disponiblesTarifCroissant();
    }

    // Scenario 18
    @GetMapping("/tri/tarif-decroissant")
    public List<VehiculeResponseDto> tarifDecroissant() {

        return service.tarifDecroissant();
    }
}
