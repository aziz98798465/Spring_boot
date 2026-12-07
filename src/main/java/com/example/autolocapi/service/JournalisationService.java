
package com.example.autolocapi.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class JournalisationService {

    private static final Logger logger =
            LoggerFactory.getLogger(JournalisationService.class);

    public void journaliser(String message) {
        logger.info(message);
    }
}
