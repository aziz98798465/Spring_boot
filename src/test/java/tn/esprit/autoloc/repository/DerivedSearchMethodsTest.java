package tn.esprit.autoloc.repository;

import org.junit.jupiter.api.Test;
import org.springframework.data.repository.query.parser.PartTree;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class DerivedSearchMethodsTest {

    @Test
    void lesNomsDesRecherchesCorrespondentAuxProprietesDesEntites() {
        verifierMethodesDerivees(VehiculeRepository.class, Vehicule.class);
        verifierMethodesDerivees(AgenceRepository.class, Agence.class);
        verifierMethodesDerivees(ReservationRepository.class, Reservation.class);
        verifierMethodesDerivees(MaintenanceRepository.class, Maintenance.class);
    }

    private void verifierMethodesDerivees(
            Class<?> repositoryType, Class<?> entityType) {
        List<Method> queryMethods = Arrays.stream(repositoryType.getDeclaredMethods())
                .filter(method -> method.getName().startsWith("find")
                        || method.getName().startsWith("exists"))
                .toList();

        queryMethods.forEach(method -> assertDoesNotThrow(
                () -> new PartTree(method.getName(), entityType),
                method.getName()));
    }
}
