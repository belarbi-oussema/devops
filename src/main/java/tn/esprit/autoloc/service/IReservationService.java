package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    List<Reservation> afficherToutesReservations();
    Reservation afficherReservationById(Long id);
    void supprimerReservation(Long id);

    // ===== Atelier Keywords =====
    List<Reservation> afficherReservationsDebutApres(LocalDate date);
    List<Reservation> afficherReservationsFinAvant(LocalDate date);

    // ===== Atelier JPQL =====
    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();
}
