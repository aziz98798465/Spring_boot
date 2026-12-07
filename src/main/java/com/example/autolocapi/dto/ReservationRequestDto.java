package com.example.autolocapi.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import com.example.autolocapi.domain.StatutReservation;

import java.time.LocalDate;

@Data
public class ReservationRequestDto {

    @NotNull
    private LocalDate dateDebut;

    @NotNull
    private LocalDate dateFin;

    @NotNull
    private StatutReservation statut;

    @NotNull
    private Long idClient;

    @NotNull
    private Long idVehicule;
}