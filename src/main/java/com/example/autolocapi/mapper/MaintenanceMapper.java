package com.example.autolocapi.mapper;

import com.example.autolocapi.domain.Maintenance;
import com.example.autolocapi.dto.MaintenanceRequestDto;
import com.example.autolocapi.dto.MaintenanceResponseDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    @Mapping(target = "idVehicule",
            source = "vehicule.idVehicule")
    @Mapping(target = "immatriculationVehicule",
            source = "vehicule.immatriculation")
    MaintenanceResponseDto toDto(Maintenance maintenance);

    @Mapping(target = "idMaintenance", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    Maintenance toEntity(MaintenanceRequestDto dto);

    List<MaintenanceResponseDto> toDtoList(
            List<Maintenance> maintenances);

    @Mapping(target = "idMaintenance", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    void updateEntity(MaintenanceRequestDto dto,
                      @MappingTarget Maintenance maintenance);
}