
package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.web.dto.ReservationMapper;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@Transactional
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ReservationMapper reservationMapper;

    public ReservationServiceImpl(
            ReservationRepository reservationRepository,
            ClientRepository clientRepository,
            VehiculeRepository vehiculeRepository,
            ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.clientRepository = clientRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.reservationMapper = reservationMapper;
    }

    @Override
    public ReservationDTO ajouterReservation(ReservationDTO dto) {
        Reservation reservation = new Reservation();
        appliquerDTO(reservation, dto);

        Reservation enregistree = reservationRepository.save(reservation);
        return toDTO(enregistree);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDTO> afficherReservations() {
        return reservationRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ReservationDTO> afficherReservationParId(Long id) {
        return reservationRepository.findById(id)
                .map(this::toDTO);
    }

    @Override
    public ReservationDTO modifierReservation(Long id, ReservationDTO dto) {
        Reservation existante = reservationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Réservation introuvable : " + id));

        appliquerDTO(existante, dto);

        Reservation modifiee = reservationRepository.save(existante);
        return toDTO(modifiee);
    }

    private void appliquerDTO(Reservation reservation, ReservationDTO dto) {
        reservation.setDateDebut(dto.getDateDebut());
        reservation.setDateFin(dto.getDateFin());
        reservation.setStatut(dto.getStatut());

        if (dto.getIdClient() == null) {
            throw new IllegalArgumentException("L'identifiant du client est obligatoire.");
        }

        if (dto.getIdVehicule() == null) {
            throw new IllegalArgumentException("L'identifiant du véhicule est obligatoire.");
        }

        Client client = clientRepository.findById(dto.getIdClient())
                .orElseThrow(() -> new NoSuchElementException(
                        "Client introuvable : " + dto.getIdClient()));

        Vehicule vehicule = vehiculeRepository.findById(dto.getIdVehicule())
                .orElseThrow(() -> new NoSuchElementException(
                        "Véhicule introuvable : " + dto.getIdVehicule()));

        reservation.setClient(client);
        reservation.setVehicule(vehicule);
    }

    @Override
    public void supprimerReservation(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new NoSuchElementException(
                    "Réservation introuvable : " + id);
        }

        reservationRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> afficherReservationsDto() {
        return reservationRepository.findAll().stream()
                .map(reservationMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> afficherReservationsParClient(
            Long idClient) {
        if (!clientRepository.existsById(idClient)) {
            throw new NoSuchElementException(
                    "Client introuvable : " + idClient);
        }
        return reservationRepository.findByClientIdClient(idClient).stream()
                .map(reservationMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> rechercherDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date).stream()
                .map(reservationMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDto> rechercherFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date).stream()
                .map(reservationMapper::toResponseDto)
                .toList();
    }

    private ReservationDTO toDTO(Reservation reservation) {
        ReservationDTO dto = new ReservationDTO();
        dto.setIdReservation(reservation.getIdReservation());
        dto.setDateDebut(reservation.getDateDebut());
        dto.setDateFin(reservation.getDateFin());
        dto.setStatut(reservation.getStatut());
        if (reservation.getClient() != null) {
            dto.setIdClient(reservation.getClient().getIdClient());
        }
        if (reservation.getVehicule() != null) {
            dto.setIdVehicule(reservation.getVehicule().getIdVehicule());
        }
        return dto;
    }
}
