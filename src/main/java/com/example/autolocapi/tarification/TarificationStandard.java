
package com.example.autolocapi.tarification;

import org.springframework.stereotype.Component;

@Component("standard")
public class TarificationStandard
        implements StrategieTarification {

    @Override
    public double calculer(double tarifJournalier, int jours) {
        return tarifJournalier * jours;
    }
}
