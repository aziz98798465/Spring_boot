package com.example.autolocapi.mapper;

import com.example.autolocapi.domain.Agence;
import com.example.autolocapi.dto.AgenceRequestDto;
import com.example.autolocapi.dto.AgenceResponseDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgenceMapper {

    AgenceResponseDto toDto(Agence agence);

    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "employes", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    Agence toEntity(AgenceRequestDto dto);

    List<AgenceResponseDto> toDtoList(List<Agence> agences);

    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "employes", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    void updateEntity(AgenceRequestDto dto,
                      @MappingTarget Agence agence);
}