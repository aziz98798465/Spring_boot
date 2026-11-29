
package tn.esprit.autoloc.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.service.IClientService;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import jakarta.validation.Valid;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final IClientService clientService;

    public ClientController(IClientService clientService) {
        this.clientService = clientService;
    }

    // Afficher tous les clients
    @GetMapping
    public List<ClientResponseDto> afficherClients() {
        return clientService.afficherClients();
    }

    // Afficher un client par son ID
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDto> afficherClientParId(
            @PathVariable Long id) {

        return clientService.afficherClientParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Ajouter un client avec validation
    @PostMapping
    public ResponseEntity<ClientResponseDto> ajouterClient(
            @Valid @RequestBody ClientRequestDto request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clientService.ajouterClient(request));
    }

    // Modifier un client avec validation
    @PutMapping("/{id}")
    public ResponseEntity<ClientResponseDto> modifierClient(
            @PathVariable Long id,
            @Valid @RequestBody ClientRequestDto request) {

        try {
            return ResponseEntity.ok(
                    clientService.modifierClient(id, request));

        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Supprimer un client
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerClient(
            @PathVariable Long id) {

        try {
            clientService.supprimerClient(id);

            return ResponseEntity.noContent().build();

        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
