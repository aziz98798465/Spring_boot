package com.example.autolocapi.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class EquipementRequestDto {

    @NotBlank
    private String libelle;
}