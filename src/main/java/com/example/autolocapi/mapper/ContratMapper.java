package com.example.autolocapi.mapper;

import com.example.autolocapi.domain.Contrat;
import com.example.autolocapi.dto.ContratRequestDto;
import com.example.autolocapi.dto.ContratResponseDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContratMapper {

    @Mapping(target = "idReservation",
            source = "reservation.idReservation")
    ContratResponseDto toDto(Contrat contrat);

    @Mapping(target = "idContrat", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    Contrat toEntity(ContratRequestDto dto);

    List<ContratResponseDto> toDtoList(List<Contrat> contrats);

    @Mapping(target = "idContrat", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    void updateEntity(ContratRequestDto dto,
                      @MappingTarget Contrat contrat);
}