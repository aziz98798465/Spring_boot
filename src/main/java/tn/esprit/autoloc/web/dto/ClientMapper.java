package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Client;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientResponseDto toResponseDto(Client client);

    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription",
            expression = "java(java.time.LocalDate.now())")
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDto request);
}
