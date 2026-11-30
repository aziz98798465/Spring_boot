
package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.dto.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @GetMapping
    public List<VehiculeDTO> afficherVehicules() {
        return vehiculeService.afficherTous()
                .stream()
                .map(VehiculeMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehiculeDTO> afficherVehiculeParId(
            @PathVariable Long id) {

        return vehiculeService.afficherParId(id)
                .map(VehiculeMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/disponibles")
    public Page<VehiculeDTO> afficherDisponibles(Pageable pageable) {
        return vehiculeService.rechercherDisponibles(pageable)
                .map(VehiculeMapper::toDTO);
    }

    @GetMapping("/recherche")
    public Page<VehiculeDTO> rechercher(
            @RequestParam String ville,
            @RequestParam CategorieVehicule categorie,
            Pageable pageable) {
        return vehiculeService.rechercherParVilleEtCategorie(
                        ville, categorie, pageable)
                .map(VehiculeMapper::toDTO);
    }

    @GetMapping("/recherche/marque")
    public List<VehiculeDTO> rechercherParMarque(@RequestParam String marque) {
        return convertir(vehiculeService.rechercherParMarque(marque));
    }

    @GetMapping("/recherche/categorie")
    public List<VehiculeDTO> rechercherParCategorie(
            @RequestParam CategorieVehicule categorie) {
        return convertir(vehiculeService.rechercherParCategorie(categorie));
    }

    @GetMapping("/recherche/marque-contient")
    public List<VehiculeDTO> rechercherMarqueContenant(
            @RequestParam String texte) {
        return convertir(vehiculeService.rechercherParMarqueContenant(texte));
    }

    @GetMapping("/recherche/modele-commence-par")
    public List<VehiculeDTO> rechercherModeleCommencantPar(
            @RequestParam String prefixe) {
        return convertir(
                vehiculeService.rechercherParModeleCommencantPar(prefixe));
    }

    @GetMapping("/recherche/tarif-superieur")
    public List<VehiculeDTO> rechercherTarifSuperieur(
            @RequestParam BigDecimal tarif) {
        return convertir(vehiculeService.rechercherAvecTarifSuperieurA(tarif));
    }

    @GetMapping("/recherche/tarif-inferieur")
    public List<VehiculeDTO> rechercherTarifInferieur(
            @RequestParam BigDecimal tarif) {
        return convertir(vehiculeService.rechercherAvecTarifInferieurA(tarif));
    }

    @GetMapping("/recherche/tarif-minimum")
    public List<VehiculeDTO> rechercherTarifMinimum(
            @RequestParam BigDecimal tarif) {
        return convertir(
                vehiculeService.rechercherAvecTarifSuperieurOuEgalA(tarif));
    }

    @GetMapping("/recherche/marque-disponible")
    public List<VehiculeDTO> rechercherMarqueDisponible(
            @RequestParam String marque) {
        return convertir(vehiculeService.rechercherParMarqueEtStatut(
                marque, StatutVehicule.DISPONIBLE));
    }

    @GetMapping("/recherche/suv-ou-berline")
    public List<VehiculeDTO> rechercherSuvOuBerline() {
        return convertir(vehiculeService.rechercherSuvOuBerline());
    }

    @GetMapping("/recherche/marque-tarif-inferieur")
    public List<VehiculeDTO> rechercherMarqueTarifInferieur(
            @RequestParam String marque,
            @RequestParam BigDecimal tarif) {
        return convertir(
                vehiculeService.rechercherParMarqueEtTarifMaximum(marque, tarif));
    }

    @GetMapping("/disponibles/tarif-croissant")
    public List<VehiculeDTO> afficherDisponiblesParTarifCroissant() {
        return convertir(
                vehiculeService.rechercherDisponiblesParTarifCroissant());
    }

    @GetMapping("/tarif-decroissant")
    public List<VehiculeDTO> afficherParTarifDecroissant() {
        return convertir(vehiculeService.rechercherParTarifDecroissant());
    }

    @PostMapping
    public ResponseEntity<VehiculeDTO> ajouterVehicule(
            @Valid @RequestBody VehiculeDTO vehiculeDTO) {

        Vehicule vehicule = VehiculeMapper.toEntity(vehiculeDTO);
        vehicule.setIdVehicule(null);

        Vehicule nouveauVehicule = vehiculeService.ajouter(vehicule);
        VehiculeDTO dto = VehiculeMapper.toDTO(nouveauVehicule);

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehiculeDTO> modifierVehicule(
            @PathVariable Long id,
            @Valid @RequestBody VehiculeDTO vehiculeDTO) {

        try {
            Vehicule vehicule = VehiculeMapper.toEntity(vehiculeDTO);
            Vehicule modifie = vehiculeService.modifier(id, vehicule);
            return ResponseEntity.ok(VehiculeMapper.toDTO(modifie));
        } catch (java.util.NoSuchElementException exception) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerVehicule(
            @PathVariable Long id) {

        try {
            vehiculeService.supprimer(id);
        } catch (java.util.NoSuchElementException exception) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    private List<VehiculeDTO> convertir(List<Vehicule> vehicules) {
        return vehicules.stream().map(VehiculeMapper::toDTO).toList();
    }
}
