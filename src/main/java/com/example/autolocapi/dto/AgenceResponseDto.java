package com.example.autolocapi.dto;

import lombok.Data;

@Data
public class AgenceResponseDto {

    private Long idAgence;
    private String nom;
    private String ville;
    private String adresse;
    private String telephone;
}