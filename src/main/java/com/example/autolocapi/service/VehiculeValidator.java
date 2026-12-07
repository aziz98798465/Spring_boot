
package com.example.autolocapi.service;

import com.example.autolocapi.domain.Vehicule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class VehiculeValidator {

    public void valider(Vehicule vehicule) {

        if (vehicule == null) {
            throw new IllegalArgumentException(
                    "Le vehicule ne peut pas etre null");
        }

        if (vehicule.getTarifJournalier() == null ||
                vehicule.getTarifJournalier()
                        .compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Le tarif journalier doit etre positif");
        }
    }
}
