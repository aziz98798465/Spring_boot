package tn.esprit.autoloc.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.AgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
public class AgenceController {

    private final AgenceService agenceService;

    public AgenceController(AgenceService agenceService) {
        this.agenceService = agenceService;
    }

    @GetMapping("/recherche/ville")
    public List<Agence> rechercherParVille(@RequestParam String ville) {
        return agenceService.rechercherParVille(ville);
    }

    @GetMapping("/recherche/nom-termine-par")
    public List<Agence> rechercherNomSeTerminantPar(
            @RequestParam String suffixe) {
        return agenceService.rechercherNomSeTerminantPar(suffixe);
    }
}
