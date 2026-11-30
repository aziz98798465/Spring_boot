package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.service.vehicule.GestionVehiculeEcriture;
import tn.esprit.autoloc.service.vehicule.GestionVehiculeLecture;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService
        extends GestionVehiculeLecture, GestionVehiculeEcriture {

    double calculerTarif(Vehicule vehicule, int nombreJours);

    Page<Vehicule> rechercherDisponibles(Pageable pageable);

    Page<Vehicule> rechercherParVilleEtCategorie(
            String ville, CategorieVehicule categorie, Pageable pageable);

    List<Vehicule> rechercherParMarque(String marque);

    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);

    List<Vehicule> rechercherParMarqueContenant(String texte);

    List<Vehicule> rechercherParModeleCommencantPar(String prefixe);

    List<Vehicule> rechercherAvecTarifSuperieurA(BigDecimal tarif);

    List<Vehicule> rechercherAvecTarifInferieurA(BigDecimal tarif);

    List<Vehicule> rechercherAvecTarifSuperieurOuEgalA(BigDecimal tarif);

    List<Vehicule> rechercherParMarqueEtStatut(
            String marque, StatutVehicule statut);

    List<Vehicule> rechercherSuvOuBerline();

    List<Vehicule> rechercherParMarqueEtTarifMaximum(
            String marque, BigDecimal tarifMaximum);

    List<Vehicule> rechercherDisponiblesParTarifCroissant();

    List<Vehicule> rechercherParTarifDecroissant();
}
