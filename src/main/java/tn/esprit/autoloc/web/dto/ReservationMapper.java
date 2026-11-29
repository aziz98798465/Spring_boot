package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Reservation;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "client.nom", target = "clientNom")
    @Mapping(source = "client.prenom", target = "clientPrenom")
    @Mapping(source = "vehicule.marque", target = "vehiculeMarque")
    @Mapping(source = "vehicule.modele", target = "vehiculeModele")
    @Mapping(source = "vehicule.immatriculation",
            target = "vehiculeImmatriculation")
    ReservationResponseDto toResponseDto(Reservation reservation);
}
