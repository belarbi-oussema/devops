package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservations")
@Tag(name = "Reservation", description = "Gestion des réservations")
public class ReservationController {
    private final IReservationService reservationService;

    @Operation(summary = "Afficher toutes les réservations", description = "Retourne la liste de toutes les réservations")
    @GetMapping("/afficherToutesReservations")
    public List<Reservation> getAllReservations() {
        return reservationService.afficherToutesReservations();
    }

    @Operation(summary = "Afficher une réservation par id", description = "Retourne la réservation correspondant à l'identifiant")
    @GetMapping("/afficherReservationById/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.afficherReservationById(id);
    }

    @Operation(summary = "Ajouter une réservation", description = "Crée une nouvelle réservation")
    @PostMapping("/ajouterReservation")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @Operation(summary = "Modifier une réservation", description = "Met à jour une réservation existante (idReservation requis)")
    @PutMapping("/modifierReservation")
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @Operation(summary = "Supprimer une réservation", description = "Supprime la réservation à partir de son identifiant")
    @DeleteMapping("/supprimerReservation/{idReservation}")
    public void supprimerReservation(@PathVariable Long idReservation) {
        reservationService.supprimerReservation(idReservation);
    }

    // ===================== Atelier Keywords =====================================

    @Operation(summary = "Réservations dont le début est après une date", description = "Keyword : After (format AAAA-MM-JJ)")
    @GetMapping("/afficherReservationsDebutApres/{date}")
    public List<Reservation> getReservationsDebutApres(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.afficherReservationsDebutApres(date);
    }

    @Operation(summary = "Réservations dont la fin est avant une date", description = "Keyword : Before (format AAAA-MM-JJ)")
    @GetMapping("/afficherReservationsFinAvant/{date}")
    public List<Reservation> getReservationsFinAvant(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.afficherReservationsFinAvant(date);
    }

    // ===================== Atelier JPQL =====================================

    @Operation(summary = "Afficher les réservations d'un client", description = "JPQL : SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    @GetMapping("/afficherReservationsParClient/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @Operation(summary = "Compter les réservations de chaque client", description = "JPQL : COUNT + GROUP BY (retourne [nom du client, nombre de réservations])")
    @GetMapping("/compterReservationsParClient")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}
