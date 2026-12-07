
package com.example.autolocapi.factory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FacturePDF implements Facture {

    private static final Logger logger =
            LoggerFactory.getLogger(FacturePDF.class);

    @Override
    public void generer() {
        logger.info("Generation de la facture PDF");
    }
}
