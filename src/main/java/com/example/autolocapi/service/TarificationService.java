
package com.example.autolocapi.service;

import com.example.autolocapi.tarification.StrategieTarification;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class TarificationService {

    private final Map<String, StrategieTarification> strategies;

    public TarificationService(
            Map<String, StrategieTarification> strategies) {

        this.strategies = strategies;
    }

    public double calculerTarif(
            String type,
            double tarifJournalier,
            int jours) {

        if (tarifJournalier <= 0 ||
                !Double.isFinite(tarifJournalier)) {

            throw new IllegalArgumentException(
                    "Le tarif journalier doit etre positif");
        }

        if (jours <= 0) {
            throw new IllegalArgumentException(
                    "Le nombre de jours doit etre positif");
        }

        StrategieTarification strategie =
                strategies.get(type);

        if (strategie == null) {
            throw new IllegalArgumentException(
                    "Type de tarification inconnu : " + type);
        }

        return strategie.calculer(tarifJournalier, jours);
    }
}
