package tn.esprit.autoloc.web.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.Vehicule;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReservationMapperTest {

    private final ReservationMapper mapper = new ReservationMapperImpl();

    @Test
    void doitAplatirLesInformationsDuClientEtDuVehicule() {
        Client client = new Client();
        client.setNom("Ben Ali");
        client.setPrenom("Amine");

        Vehicule vehicule = new Vehicule();
        vehicule.setMarque("Toyota");
        vehicule.setModele("Corolla");
        vehicule.setImmatriculation("123 TUN 2026");

        Reservation reservation = new Reservation();
        reservation.setIdReservation(12L);
        reservation.setDateDebut(LocalDate.of(2026, 11, 20));
        reservation.setDateFin(LocalDate.of(2026, 11, 23));
        reservation.setStatut(StatutReservation.CONFIRMEE);
        reservation.setClient(client);
        reservation.setVehicule(vehicule);

        ReservationResponseDto response = mapper.toResponseDto(reservation);

        assertEquals("Ben Ali", response.getClientNom());
        assertEquals("Amine", response.getClientPrenom());
        assertEquals("Toyota", response.getVehiculeMarque());
        assertEquals("Corolla", response.getVehiculeModele());
        assertEquals("123 TUN 2026",
                response.getVehiculeImmatriculation());
    }
}
