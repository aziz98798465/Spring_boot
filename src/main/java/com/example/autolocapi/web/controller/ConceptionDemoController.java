
package com.example.autolocapi.web.controller;

import com.example.autolocapi.factory.Facture;
import com.example.autolocapi.factory.FactureFactory;

import com.example.autolocapi.lsp.VehiculeMotorise;
import com.example.autolocapi.lsp.VoitureMotorisee;
import com.example.autolocapi.lsp.VehiculeNonMotorise;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/conception")
public class ConceptionDemoController {

    // Test du pattern Factory
    @GetMapping("/facture")
    public String testerFactory(
            @RequestParam String type) {

        try {
            Facture facture =
                    FactureFactory.creerFacture(type);

            facture.generer();

            return "Demonstration de facture "
                    + type + " executee";

        } catch (IllegalArgumentException e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    e.getMessage()
            );
        }
    }

    // Test du principe LSP
    @GetMapping("/voiture")
    public String testerVoiture() {

        VehiculeMotorise voiture =
                new VoitureMotorisee();

        return voiture.demarrerMoteur();
    }

    // Test du vehicule non motorise
    @GetMapping("/vehicule-non-motorise")
    public String testerVehiculeNonMotorise() {

        VehiculeNonMotorise vehicule =
                new VehiculeNonMotorise();

        return vehicule.avancer();
    }
}
