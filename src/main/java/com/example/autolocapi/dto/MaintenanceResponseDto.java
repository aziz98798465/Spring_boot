package com.example.autolocapi.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MaintenanceResponseDto {

    private Long idMaintenance;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String description;

    private Long idVehicule;
    private String immatriculationVehicule;
}