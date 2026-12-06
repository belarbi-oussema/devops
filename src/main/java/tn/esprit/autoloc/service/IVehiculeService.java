package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> afficherToutesVehicules();
    Vehicule afficherVehiculeById(Long id);
    void supprimerVehicule(Long id);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // ===== Atelier Keywords =====
    List<Vehicule> afficherVehiculesParMarque(String marque);
    List<Vehicule> afficherVehiculesParCategorie(CategorieVehicule categorie);
    List<Vehicule> afficherVehiculesDisponibles();
    List<Vehicule> rechercherVehiculesMarqueContenant(String texte);
    List<Vehicule> rechercherVehiculesModeleCommencePar(String texte);
    List<Vehicule> afficherVehiculesTarifSuperieur(BigDecimal tarif);
    List<Vehicule> afficherVehiculesTarifInferieur(BigDecimal tarif);
    List<Vehicule> afficherVehiculesTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> afficherVehiculesDisponiblesParMarque(String marque);
    List<Vehicule> afficherVehiculesSuvOuBerline();
    List<Vehicule> afficherVehiculesParMarqueEtTarifInferieur(String marque, BigDecimal tarif);
    List<Vehicule> afficherVehiculesDisponiblesTarifCroissant();
    List<Vehicule> afficherVehiculesTarifDecroissant();

    // ===== Atelier JPQL =====
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();
}
