
package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    Page<Vehicule> findByStatut(StatutVehicule statut, Pageable pageable);

    Page<Vehicule> findByAgenceVilleIgnoreCaseAndCategorie(
            String ville, CategorieVehicule categorie, Pageable pageable);

    boolean existsByImmatriculationIgnoreCase(String immatriculation);

    List<Vehicule> findByMarque(String marque);

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByMarqueContainingIgnoreCase(String marque);

    List<Vehicule> findByModeleStartingWithIgnoreCase(String modele);

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    List<Vehicule> findByMarqueAndStatut(
            String marque, StatutVehicule statut);

    List<Vehicule> findByCategorieOrCategorie(
            CategorieVehicule premiere, CategorieVehicule seconde);

    List<Vehicule> findByMarqueAndTarifJournalierLessThan(
            String marque, BigDecimal tarif);

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut);

    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}
