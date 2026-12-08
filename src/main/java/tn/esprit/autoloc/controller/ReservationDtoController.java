package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.ReservationResponseDto;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;

/**
 * Activité DTO - Scénario 2 : consultation des réservations via DTO.
 */
@RestController
@AllArgsConstructor
@RequestMapping("/api/reservations")
@Tag(name = "Reservation (DTO)", description = "Consultation des réservations via DTO")
public class ReservationDtoController {
    private final IReservationService reservationService;

    @Operation(summary = "Consulter toutes les réservations (DTO)", description = "Infos essentielles de la réservation, du client et du véhicule")
    @GetMapping
    public List<ReservationResponseDto> getAllReservations() {
        return reservationService.afficherReservationsDto();
    }

    @Operation(summary = "Consulter les réservations d'un client (DTO)", description = "Filtre par identifiant du client")
    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.afficherReservationsDtoParClient(idClient);
    }
}
