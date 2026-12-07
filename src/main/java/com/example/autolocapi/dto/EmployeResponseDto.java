package com.example.autolocapi.dto;

import lombok.Data;
import com.example.autolocapi.domain.RoleEmploye;

@Data
public class EmployeResponseDto {

    private Long idEmploye;
    private String nom;
    private String prenom;
    private RoleEmploye role;
    private Long idAgence;
    private String nomAgence;
}