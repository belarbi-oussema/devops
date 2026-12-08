package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationResponseDto;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class IReservationServiceImp implements IReservationService {
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    // ===== DTO =====

    @Override
    public List<ReservationResponseDto> afficherReservationsDto() {
        return reservationMapper.toResponseDtoList(reservationRepository.findAllWithClientAndVehicule());
    }

    @Override
    public List<ReservationResponseDto> afficherReservationsDtoParClient(Long idClient) {
        return reservationMapper.toResponseDtoList(reservationRepository.findByClientIdWithVehicule(idClient));
    }

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> afficherToutesReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation afficherReservationById(Long id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public void supprimerReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    // ===================== Atelier Keywords =====================================

    @Override
    public List<Reservation> afficherReservationsDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    @Override
    public List<Reservation> afficherReservationsFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }

    // ===================== Atelier JPQL =====================================

    @Override
    public List<Reservation> getReservationsByClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return reservationRepository.countReservationsByClient();
    }
}
