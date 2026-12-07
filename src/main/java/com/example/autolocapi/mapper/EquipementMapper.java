package com.example.autolocapi.mapper;

import com.example.autolocapi.domain.Equipement;
import com.example.autolocapi.dto.EquipementRequestDto;
import com.example.autolocapi.dto.EquipementResponseDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipementMapper {

    EquipementResponseDto toDto(Equipement equipement);

    @Mapping(target = "idEquipement", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    Equipement toEntity(EquipementRequestDto dto);

    List<EquipementResponseDto> toDtoList(
            List<Equipement> equipements);

    @Mapping(target = "idEquipement", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    void updateEntity(EquipementRequestDto dto,
                      @MappingTarget Equipement equipement);
}