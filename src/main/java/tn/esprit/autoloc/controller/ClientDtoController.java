package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.service.IClientService;

import java.net.URI;

/**
 * Activité DTO - Scénario 1 : l'API n'expose plus l'entité Client.
 */
@RestController
@AllArgsConstructor
@RequestMapping("/api/clients")
@Tag(name = "Client (DTO)", description = "Gestion des clients via DTO")
public class ClientDtoController {
    private final IClientService clientService;

    @Operation(summary = "Ajouter un client (DTO)", description = "Nom et prénom obligatoires ; email et téléphone facultatifs")
    @PostMapping
    public ResponseEntity<ClientResponseDto> creerClient(@Valid @RequestBody ClientRequestDto dto) {
        ClientResponseDto cree = clientService.creerClient(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(cree.getId()).toUri();
        return ResponseEntity.created(location).body(cree);
    }

    @Operation(summary = "Consulter un client par id (DTO)", description = "Retourne id, nom, prénom et téléphone")
    @GetMapping("/{id}")
    public ClientResponseDto consulterClient(@PathVariable Long id) {
        return clientService.consulterClient(id);
    }
}
