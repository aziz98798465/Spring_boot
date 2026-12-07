package com.example.autolocapi.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import com.example.autolocapi.domain.ModePaiement;

import java.time.LocalDate;
import java.math.BigDecimal;

@Data
public class PaiementRequestDto {

    @NotNull
    @Positive
    private BigDecimal montant;

    @NotNull
    private LocalDate datePaiement;

    @NotNull
    private ModePaiement modePaiement;

    @NotNull
    private Long idContrat;
}