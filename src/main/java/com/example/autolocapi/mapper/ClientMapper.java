package com.example.autolocapi.mapper;

import com.example.autolocapi.domain.Client;
import com.example.autolocapi.dto.ClientRequestDto;
import com.example.autolocapi.dto.ClientResponseDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientResponseDto toDto(Client client);

    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDto dto);

    List<ClientResponseDto> toDtoList(List<Client> clients);

    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    void updateEntity(ClientRequestDto dto,
                      @MappingTarget Client client);
}