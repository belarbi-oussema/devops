package tn.esprit.autoloc.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * DTO "aplati" d'une réservation : infos essentielles du client et du véhicule,
 * sans exposer les objets Client et Vehicule.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReservationResponseDto {

    private Long id;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String statut;

    private String clientNom;
    private String clientPrenom;

    private String vehiculeMarque;
    private String vehiculeModele;
    private String vehiculeImmatriculation;
}
