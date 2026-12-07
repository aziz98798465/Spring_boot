package com.example.autolocapi.dto;

import lombok.Data;
import com.example.autolocapi.domain.StatutReservation;

import java.time.LocalDate;

@Data
public class ReservationResponseDto {

    private Long idReservation;

    private LocalDate dateDebut;
    private LocalDate dateFin;

    private StatutReservation statut;

    private String nomClient;
    private String prenomClient;

    private String marqueVehicule;
    private String modeleVehicule;
    private String immatriculationVehicule;
}