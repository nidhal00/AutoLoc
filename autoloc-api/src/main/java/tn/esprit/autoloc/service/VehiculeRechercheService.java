package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;

/** Recherches de véhicules (SRP : séparées du CRUD). Retournent des DTO. */
public interface VehiculeRechercheService {

    List<VehiculeDTO> parMarque(String marque);                                          // 1

    List<VehiculeDTO> parCategorie(CategorieVehicule categorie);                          // 2

    List<VehiculeDTO> disponibles();                                                      // 3

    List<VehiculeDTO> marqueContient(String texte);                                       // 5

    List<VehiculeDTO> modeleCommencePar(String prefixe);                                  // 6

    List<VehiculeDTO> tarifSuperieurA(BigDecimal tarif);                                  // 8

    List<VehiculeDTO> tarifInferieurA(BigDecimal tarif);                                  // 9

    List<VehiculeDTO> tarifSuperieurOuEgalA(BigDecimal tarif);                            // 10

    List<VehiculeDTO> parMarqueEtStatut(String marque, StatutVehicule statut);            // 11

    List<VehiculeDTO> parCategorieOuCategorie(CategorieVehicule c1, CategorieVehicule c2); // 12

    List<VehiculeDTO> parMarqueEtTarifInferieurA(String marque, BigDecimal tarif);        // 13

    List<VehiculeDTO> disponiblesTriesParTarifCroissant();                                // 17

    List<VehiculeDTO> tousTriesParTarifDecroissant();                                     // 18

    VehiculeDTO parImmatriculation(String immatriculation);                               // bonus Optional
}
