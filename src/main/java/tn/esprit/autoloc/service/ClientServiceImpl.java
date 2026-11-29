
package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.web.dto.ClientMapper;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@Transactional
public class ClientServiceImpl implements IClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public ClientServiceImpl(ClientRepository clientRepository,
                             ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto request) {
        Client client = clientMapper.toEntity(request);
        return clientMapper.toResponseDto(clientRepository.save(client));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientResponseDto> afficherClients() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClientResponseDto> afficherClientParId(Long id) {
        return clientRepository.findById(id)
                .map(clientMapper::toResponseDto);
    }

    @Override
    public ClientResponseDto modifierClient(Long id,
                                             ClientRequestDto request) {
        Client existant = clientRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Client introuvable : " + id));

        existant.setNom(request.getNom());
        existant.setPrenom(request.getPrenom());
        existant.setEmail(request.getEmail());
        existant.setTelephone(request.getTelephone());

        return clientMapper.toResponseDto(clientRepository.save(existant));
    }

    @Override
    public void supprimerClient(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new NoSuchElementException(
                    "Client introuvable : " + id);
        }

        clientRepository.deleteById(id);
    }
}
