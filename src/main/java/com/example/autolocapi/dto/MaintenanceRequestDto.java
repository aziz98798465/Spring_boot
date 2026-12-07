package com.example.autolocapi.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Data
public class MaintenanceRequestDto {

    @NotNull
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @NotBlank
    private String description;

    @NotNull
    private Long idVehicule;
}