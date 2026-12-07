
package com.example.autolocapi.web.controller;

import com.example.autolocapi.service.TarificationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/tarification")
public class TarificationController {

    private final TarificationService tarificationService;

    public TarificationController(
            TarificationService tarificationService) {

        this.tarificationService = tarificationService;
    }

    @GetMapping("/calculer")
    public double calculer(
            @RequestParam String type,
            @RequestParam double tarifJournalier,
            @RequestParam int jours) {

        try {
            return tarificationService.calculerTarif(
                    type, tarifJournalier, jours);

        } catch (IllegalArgumentException e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    e.getMessage());
        }
    }
}
