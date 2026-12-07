package com.example.autolocapi.dto;

import lombok.Data;
import com.example.autolocapi.domain.ModePaiement;

import java.time.LocalDate;
import java.math.BigDecimal;

@Data
public class PaiementResponseDto {

    private Long idPaiement;
    private BigDecimal montant;
    private LocalDate datePaiement;
    private ModePaiement modePaiement;
    private Long idContrat;
}