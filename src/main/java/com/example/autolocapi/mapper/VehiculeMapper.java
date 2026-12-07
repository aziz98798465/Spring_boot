package com.example.autolocapi.mapper;

import com.example.autolocapi.domain.Vehicule;
import com.example.autolocapi.dto.VehiculeRequestDto;
import com.example.autolocapi.dto.VehiculeResponseDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "idAgence", source = "agence.idAgence")
    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeResponseDto toDto(Vehicule vehicule);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRequestDto dto);

    List<VehiculeResponseDto> toDtoList(
            List<Vehicule> vehicules);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    void updateEntity(VehiculeRequestDto dto,
                      @MappingTarget Vehicule vehicule);
}