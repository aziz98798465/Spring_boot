
package com.example.autolocapi.factory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FactureExcel implements Facture {

    private static final Logger logger =
            LoggerFactory.getLogger(FactureExcel.class);

    @Override
    public void generer() {
        logger.info("Generation de la facture Excel");
    }
}
