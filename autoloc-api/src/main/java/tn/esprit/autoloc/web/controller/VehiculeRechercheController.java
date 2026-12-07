package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.exception.ErrorResponse;
import tn.esprit.autoloc.service.VehiculeRechercheService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/recherche/vehicules")
@Tag(name = "Recherche - Véhicules", description = "Méthodes dérivées Spring Data JPA (Keywords)")
public class VehiculeRechercheController {

    private final VehiculeRechercheService service;

    public VehiculeRechercheController(VehiculeRechercheService service) {
        this.service = service;
    }

    @GetMapping("/marque")
    @Operation(summary = "[1] Véhicules d'une marque", description = "Repository : findByMarque")
    public List<VehiculeDTO> parMarque(@Parameter(description = "Ex : Toyota") @RequestParam String marque) {
        return service.parMarque(marque);
    }

    @GetMapping("/categorie")
    @Operation(summary = "[2] Véhicules d'une catégorie", description = "Repository : findByCategorie")
    @ApiResponse(responseCode = "400", description = "Catégorie invalide",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public List<VehiculeDTO> parCategorie(@RequestParam CategorieVehicule categorie) {
        return service.parCategorie(categorie);
    }

    @GetMapping("/disponibles")
    @Operation(summary = "[3] Véhicules DISPONIBLES", description = "Repository : findByStatut(DISPONIBLE)")
    public List<VehiculeDTO> disponibles() {
        return service.disponibles();
    }

    @GetMapping("/marque-contient")
    @Operation(summary = "[5] Marque contenant une chaîne", description = "Keyword : ContainingIgnoreCase (LIKE %x%)")
    public List<VehiculeDTO> marqueContient(@Parameter(description = "Ex : ren") @RequestParam String texte) {
        return service.marqueContient(texte);
    }

    @GetMapping("/modele-commence-par")
    @Operation(summary = "[6] Modèle commençant par une chaîne", description = "Keyword : StartingWithIgnoreCase (LIKE x%)")
    public List<VehiculeDTO> modeleCommencePar(@Parameter(description = "Ex : C") @RequestParam String prefixe) {
        return service.modeleCommencePar(prefixe);
    }

    @GetMapping("/tarif-superieur")
    @Operation(summary = "[8] Tarif supérieur à une valeur", description = "Keyword : GreaterThan (>)")
    public List<VehiculeDTO> tarifSuperieur(@Parameter(description = "Ex : 100") @RequestParam BigDecimal tarif) {
        return service.tarifSuperieurA(tarif);
    }

    @GetMapping("/tarif-inferieur")
    @Operation(summary = "[9] Tarif inférieur à une valeur", description = "Keyword : LessThan (<)")
    public List<VehiculeDTO> tarifInferieur(@Parameter(description = "Ex : 50") @RequestParam BigDecimal tarif) {
        return service.tarifInferieurA(tarif);
    }

    @GetMapping("/tarif-superieur-egal")
    @Operation(summary = "[10] Tarif supérieur ou égal à une valeur", description = "Keyword : GreaterThanEqual (>=)")
    public List<VehiculeDTO> tarifSuperieurEgal(@Parameter(description = "Ex : 80") @RequestParam BigDecimal tarif) {
        return service.tarifSuperieurOuEgalA(tarif);
    }

    @GetMapping("/marque-et-statut")
    @Operation(summary = "[11] Marque ET statut", description = "Keyword : And (findByMarqueAndStatut)")
    public List<VehiculeDTO> marqueEtStatut(@RequestParam String marque,
                                            @RequestParam(defaultValue = "DISPONIBLE") StatutVehicule statut) {
        return service.parMarqueEtStatut(marque, statut);
    }

    @GetMapping("/categorie-ou")
    @Operation(summary = "[12] Catégorie A OU catégorie B", description = "Keyword : Or (findByCategorieOrCategorie)")
    public List<VehiculeDTO> categorieOu(@RequestParam(defaultValue = "SUV") CategorieVehicule categorie1,
                                         @RequestParam(defaultValue = "BERLINE") CategorieVehicule categorie2) {
        return service.parCategorieOuCategorie(categorie1, categorie2);
    }

    @GetMapping("/marque-et-tarif-inferieur")
    @Operation(summary = "[13] Marque ET tarif inférieur à une valeur",
            description = "Keywords : And + LessThan (findByMarqueAndTarifJournalierLessThan)")
    public List<VehiculeDTO> marqueEtTarifInferieur(@RequestParam String marque,
                                                    @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return service.parMarqueEtTarifInferieurA(marque, tarif);
    }

    @GetMapping("/disponibles/tarif-croissant")
    @Operation(summary = "[17] Disponibles triés par tarif croissant",
            description = "Keyword : OrderBy...Asc (findByStatutOrderByTarifJournalierAsc)")
    public List<VehiculeDTO> disponiblesTarifCroissant() {
        return service.disponiblesTriesParTarifCroissant();
    }

    @GetMapping("/tarif-decroissant")
    @Operation(summary = "[18] Tous les véhicules triés par tarif décroissant",
            description = "Keyword : OrderBy...Desc (findAllByOrderByTarifJournalierDesc)")
    public List<VehiculeDTO> tousTarifDecroissant() {
        return service.tousTriesParTarifDecroissant();
    }

    @GetMapping("/immatriculation")
    @Operation(summary = "[Bonus] Véhicule par immatriculation",
            description = "Type de retour Optional : findByImmatriculation. 404 si aucun résultat.")
    @ApiResponse(responseCode = "404", description = "Aucun véhicule",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public VehiculeDTO parImmatriculation(@Parameter(description = "Ex : 123 TUN 4567") @RequestParam String immatriculation) {
        return service.parImmatriculation(immatriculation);
    }
}
