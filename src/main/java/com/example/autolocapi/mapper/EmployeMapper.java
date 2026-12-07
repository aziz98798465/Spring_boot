package com.example.autolocapi.mapper;

import com.example.autolocapi.domain.Employe;
import com.example.autolocapi.dto.EmployeRequestDto;
import com.example.autolocapi.dto.EmployeResponseDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(target = "idAgence", source = "agence.idAgence")
    @Mapping(target = "nomAgence", source = "agence.nom")
    EmployeResponseDto toDto(Employe employe);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeRequestDto dto);

    List<EmployeResponseDto> toDtoList(List<Employe> employes);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    void updateEntity(EmployeRequestDto dto,
                      @MappingTarget Employe employe);
}