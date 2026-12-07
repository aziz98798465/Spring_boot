package com.example.autolocapi.mapper;

import com.example.autolocapi.domain.Reservation;
import com.example.autolocapi.dto.ReservationRequestDto;
import com.example.autolocapi.dto.ReservationResponseDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(target = "nomClient", source = "client.nom")
    @Mapping(target = "prenomClient", source = "client.prenom")
    @Mapping(target = "marqueVehicule", source = "vehicule.marque")
    @Mapping(target = "modeleVehicule", source = "vehicule.modele")
    @Mapping(target = "immatriculationVehicule",
            source = "vehicule.immatriculation")
    ReservationResponseDto toDto(Reservation reservation);

    @Mapping(target = "idReservation", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Reservation toEntity(ReservationRequestDto dto);

    List<ReservationResponseDto> toDtoList(
            List<Reservation> reservations);

    @Mapping(target = "idReservation", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    void updateEntity(ReservationRequestDto dto,
                      @MappingTarget Reservation reservation);
}