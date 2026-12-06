package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicules")
@Tag(name = "Vehicule", description = "Gestion des véhicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @Operation(summary = "Afficher tous les véhicules", description = "Retourne la liste de tous les véhicules")
    @GetMapping("/afficherToutesVehicules")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.afficherToutesVehicules();
    }

    @Operation(summary = "Afficher un véhicule par id", description = "Retourne le véhicule correspondant à l'identifiant")
    @GetMapping("/afficherVehiculeById/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.afficherVehiculeById(id);
    }

    @Operation(summary = "Ajouter un véhicule", description = "Crée un nouveau véhicule")
    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @Operation(summary = "Modifier un véhicule", description = "Met à jour un véhicule existant (idVehicule requis)")
    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @Operation(summary = "Supprimer un véhicule", description = "Supprime le véhicule à partir de son identifiant")
    @DeleteMapping("/supprimerVehicule/{idVehicule}")
    public void supprimerVehicule(@PathVariable Long idVehicule) {
        vehiculeService.supprimerVehicule(idVehicule);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ===================== Atelier Keywords =====================================

    @Operation(summary = "Véhicules par marque", description = "Keyword : findByMarque")
    @GetMapping("/afficherVehiculesParMarque/{marque}")
    public List<Vehicule> getVehiculesParMarque(@PathVariable String marque) {
        return vehiculeService.afficherVehiculesParMarque(marque);
    }

    @Operation(summary = "Véhicules par catégorie", description = "Keyword : findByCategorie (CITADINE, BERLINE, SUV, UTILITAIRE)")
    @GetMapping("/afficherVehiculesParCategorie/{categorie}")
    public List<Vehicule> getVehiculesParCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.afficherVehiculesParCategorie(categorie);
    }

    @Operation(summary = "Véhicules disponibles", description = "Keyword : findByStatut (DISPONIBLE)")
    @GetMapping("/afficherVehiculesDisponibles")
    public List<Vehicule> getVehiculesDisponibles() {
        return vehiculeService.afficherVehiculesDisponibles();
    }

    @Operation(summary = "Marque contenant un texte", description = "Keyword : Containing")
    @GetMapping("/rechercherVehiculesMarqueContenant/{texte}")
    public List<Vehicule> rechercherMarqueContenant(@PathVariable String texte) {
        return vehiculeService.rechercherVehiculesMarqueContenant(texte);
    }

    @Operation(summary = "Modèle commençant par un texte", description = "Keyword : StartingWith")
    @GetMapping("/rechercherVehiculesModeleCommencePar/{texte}")
    public List<Vehicule> rechercherModeleCommencePar(@PathVariable String texte) {
        return vehiculeService.rechercherVehiculesModeleCommencePar(texte);
    }

    @Operation(summary = "Tarif supérieur à une valeur", description = "Keyword : GreaterThan")
    @GetMapping("/afficherVehiculesTarifSuperieur/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.afficherVehiculesTarifSuperieur(tarif);
    }

    @Operation(summary = "Tarif inférieur à une valeur", description = "Keyword : LessThan")
    @GetMapping("/afficherVehiculesTarifInferieur/{tarif}")
    public List<Vehicule> getVehiculesTarifInferieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.afficherVehiculesTarifInferieur(tarif);
    }

    @Operation(summary = "Tarif supérieur ou égal à une valeur", description = "Keyword : GreaterThanEqual")
    @GetMapping("/afficherVehiculesTarifSuperieurOuEgal/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieurOuEgal(@PathVariable BigDecimal tarif) {
        return vehiculeService.afficherVehiculesTarifSuperieurOuEgal(tarif);
    }

    @Operation(summary = "Véhicules disponibles d'une marque", description = "Keywords : And (marque, statut DISPONIBLE)")
    @GetMapping("/afficherVehiculesDisponiblesParMarque/{marque}")
    public List<Vehicule> getVehiculesDisponiblesParMarque(@PathVariable String marque) {
        return vehiculeService.afficherVehiculesDisponiblesParMarque(marque);
    }

    @Operation(summary = "Véhicules SUV ou BERLINE", description = "Keyword : Or (catégorie SUV ou BERLINE)")
    @GetMapping("/afficherVehiculesSuvOuBerline")
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeService.afficherVehiculesSuvOuBerline();
    }

    @Operation(summary = "Marque donnée et tarif inférieur", description = "Keywords : And + LessThan")
    @GetMapping("/afficherVehiculesParMarqueEtTarifInferieur/{marque}/{tarif}")
    public List<Vehicule> getVehiculesParMarqueEtTarifInferieur(@PathVariable String marque, @PathVariable BigDecimal tarif) {
        return vehiculeService.afficherVehiculesParMarqueEtTarifInferieur(marque, tarif);
    }

    @Operation(summary = "Disponibles par tarif croissant", description = "Keywords : OrderBy...Asc")
    @GetMapping("/afficherVehiculesDisponiblesTarifCroissant")
    public List<Vehicule> getVehiculesDisponiblesTarifCroissant() {
        return vehiculeService.afficherVehiculesDisponiblesTarifCroissant();
    }

    @Operation(summary = "Tous les véhicules par tarif décroissant", description = "Keywords : OrderBy...Desc")
    @GetMapping("/afficherVehiculesTarifDecroissant")
    public List<Vehicule> getVehiculesTarifDecroissant() {
        return vehiculeService.afficherVehiculesTarifDecroissant();
    }
    //requêtes JPQL

    @Operation(summary = "Afficher les véhicules d'une agence", description = "JPQL : SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    @GetMapping("/afficherVehiculesParAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @Operation(summary = "Compter les véhicules de chaque agence", description = "JPQL : COUNT + GROUP BY (retourne [nom de l'agence, nombre de véhicules])")
    @GetMapping("/compterVehiculesParAgence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
