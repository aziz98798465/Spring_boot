package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Vehicule;
import com.example.autolocapi.domain.CategorieVehicule;
import com.example.autolocapi.domain.StatutVehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    // Scenario 1
    List<Vehicule> findByMarque(String marque);

    // Scenario 2
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Scenario 3
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Scenario 5
    List<Vehicule> findByMarqueContaining(String marque);

    // Scenario 6
    List<Vehicule> findByModeleStartingWith(String modele);

    // Scenario 8
    List<Vehicule> findByTarifJournalierGreaterThan(
            BigDecimal tarif);

    // Scenario 9
    List<Vehicule> findByTarifJournalierLessThan(
            BigDecimal tarif);

    // Scenario 10
    List<Vehicule> findByTarifJournalierGreaterThanEqual(
            BigDecimal tarif);

    // Scenario 11
    List<Vehicule> findByMarqueAndStatut(
            String marque, StatutVehicule statut);

    // Scenario 12
    List<Vehicule> findByCategorieOrCategorie(
            CategorieVehicule categorie1,
            CategorieVehicule categorie2);

    // Scenario 13
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(
            String marque, BigDecimal tarif);

    // Scenario 17
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut);

    // Scenario 18
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}