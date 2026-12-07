
package com.example.autolocapi.web.controller;

import com.example.autolocapi.domain.Vehicule;
import com.example.autolocapi.service.VehiculeAffectationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/affectations/vehicules")
public class VehiculeAffectationController {

    private final VehiculeAffectationService service;

    public VehiculeAffectationController(
            VehiculeAffectationService service) {
        this.service = service;
    }

    @PutMapping("/{idVehicule}/affecter-agence/{idAgence}")
    public ResponseEntity<Vehicule> affecterAgence(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        return ResponseEntity.ok(
                service.affecterVehicule(
                        idVehicule, idAgence
                )
        );
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public ResponseEntity<Vehicule> affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return ResponseEntity.ok(
                service.affecterEquipement(
                        idVehicule, idEquipement
                )
        );
    }

    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public ResponseEntity<Vehicule> desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return ResponseEntity.ok(
                service.desaffecterEquipement(
                        idVehicule, idEquipement
                )
        );
    }
}
