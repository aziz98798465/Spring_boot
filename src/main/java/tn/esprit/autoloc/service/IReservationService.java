
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IReservationService {

    ReservationDTO ajouterReservation(ReservationDTO reservationDTO);

    List<ReservationDTO> afficherReservations();

    Optional<ReservationDTO> afficherReservationParId(Long id);

    ReservationDTO modifierReservation(Long id, ReservationDTO reservationDTO);

    void supprimerReservation(Long id);

    List<ReservationResponseDto> afficherReservationsDto();

    List<ReservationResponseDto> afficherReservationsParClient(Long idClient);

    List<ReservationResponseDto> rechercherDebutApres(LocalDate date);

    List<ReservationResponseDto> rechercherFinAvant(LocalDate date);
}
