package com.example.autolocapi.mapper;

import com.example.autolocapi.domain.Paiement;
import com.example.autolocapi.dto.PaiementRequestDto;
import com.example.autolocapi.dto.PaiementResponseDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementMapper {

    @Mapping(target = "idContrat", source = "contrat.idContrat")
    PaiementResponseDto toDto(Paiement paiement);

    @Mapping(target = "idPaiement", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Paiement toEntity(PaiementRequestDto dto);

    List<PaiementResponseDto> toDtoList(List<Paiement> paiements);

    @Mapping(target = "idPaiement", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    void updateEntity(PaiementRequestDto dto,
                      @MappingTarget Paiement paiement);
}