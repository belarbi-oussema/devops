package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByDateDebutAfter(LocalDate date);
    List<Reservation> findByDateFinBefore(LocalDate date);

    // ===== Atelier JPQL =====

    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    @Query("SELECT c.nom, COUNT(r) FROM Reservation r JOIN r.client c GROUP BY c.idClient, c.nom")
    List<Object[]> countReservationsByClient();

    // ===== DTO : JOIN FETCH pour charger client et véhicule en une seule requête (évite le N+1) =====

    @Query("SELECT r FROM Reservation r LEFT JOIN FETCH r.client LEFT JOIN FETCH r.vehicule")
    List<Reservation> findAllWithClientAndVehicule();

    @Query("SELECT r FROM Reservation r LEFT JOIN FETCH r.client c LEFT JOIN FETCH r.vehicule WHERE c.idClient = :idClient")
    List<Reservation> findByClientIdWithVehicule(@Param("idClient") Long idClient);
}
