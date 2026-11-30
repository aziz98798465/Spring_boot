package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.AgenceRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AgenceService {

    private final AgenceRepository agenceRepository;

    public AgenceService(AgenceRepository agenceRepository) {
        this.agenceRepository = agenceRepository;
    }

    public List<Agence> rechercherParVille(String ville) {
        return agenceRepository.findByVilleIgnoreCase(ville);
    }

    public List<Agence> rechercherNomSeTerminantPar(String suffixe) {
        return agenceRepository.findByNomEndingWithIgnoreCase(suffixe);
    }
}
