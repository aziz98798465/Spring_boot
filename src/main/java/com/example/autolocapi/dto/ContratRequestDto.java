package com.example.autolocapi.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.math.BigDecimal;

@Data
public class ContratRequestDto {

    @NotNull
    private LocalDate dateSignature;

    @NotNull
    @Positive
    private BigDecimal montantTotal;

    private boolean valide;

    @NotNull
    private Long idReservation;
}