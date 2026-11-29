
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;
import java.util.Optional;

public interface IClientService {

    ClientResponseDto ajouterClient(ClientRequestDto request);

    List<ClientResponseDto> afficherClients();

    Optional<ClientResponseDto> afficherClientParId(Long id);

    ClientResponseDto modifierClient(Long id, ClientRequestDto request);

    void supprimerClient(Long id);
}
