package com.example.autolocapi.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class AgenceRequestDto {

    @NotBlank
    private String nom;

    @NotBlank
    private String ville;

    private String adresse;
    private String telephone;
}