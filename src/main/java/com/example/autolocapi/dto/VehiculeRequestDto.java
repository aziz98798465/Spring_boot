package com.example.autolocapi.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import com.example.autolocapi.domain.CategorieVehicule;
import com.example.autolocapi.domain.StatutVehicule;

import java.math.BigDecimal;

@Data
public class VehiculeRequestDto {

    @NotBlank
    private String immatriculation;

    @NotBlank
    private String marque;

    @NotBlank
    private String modele;

    @NotNull
    private CategorieVehicule categorie;

    @NotNull
    private StatutVehicule statut;

    @NotNull
    @Positive
    private BigDecimal tarifJournalier;

    private Long idAgence;
}