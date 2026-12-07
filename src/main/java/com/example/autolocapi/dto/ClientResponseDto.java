package com.example.autolocapi.dto;

import lombok.Data;

@Data
public class ClientResponseDto {

    private Long idClient;
    private String nom;
    private String prenom;
    private String telephone;
}