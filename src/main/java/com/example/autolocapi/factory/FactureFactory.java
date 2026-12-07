
package com.example.autolocapi.factory;

public final class FactureFactory {

    // Empêche la création d'un objet FactureFactory
    private FactureFactory() {
    }

    public static Facture creerFacture(String type) {

        if ("PDF".equalsIgnoreCase(type)) {
            return new FacturePDF();
        }

        if ("EXCEL".equalsIgnoreCase(type)) {
            return new FactureExcel();
        }

        throw new IllegalArgumentException(
                "Type de facture inconnu : " + type
        );
    }
}
