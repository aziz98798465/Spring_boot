package com.example.autolocapi.dto;

import lombok.Data;
import com.example.autolocapi.domain.CategorieVehicule;
import com.example.autolocapi.domain.StatutVehicule;

import java.math.BigDecimal;

@Data
public class VehiculeResponseDto {

    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private StatutVehicule statut;
    private BigDecimal tarifJournalier;
    private Long idAgence;
    private String nomAgence;
}