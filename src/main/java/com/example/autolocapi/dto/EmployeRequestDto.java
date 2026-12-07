package com.example.autolocapi.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import com.example.autolocapi.domain.RoleEmploye;

@Data
public class EmployeRequestDto {

    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    @NotNull
    private RoleEmploye role;

    private Long idAgence;
}