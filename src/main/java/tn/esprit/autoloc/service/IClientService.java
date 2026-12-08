package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    // ===== DTO =====
    ClientResponseDto creerClient(ClientRequestDto dto);
    ClientResponseDto consulterClient(Long id);

    Client ajouterClient(Client client);
    Client modifierClient(Client client);
    List<Client> afficherToutesClients();
    Client afficherClientById(Long id);
    void supprimerClient(Long id);
}
