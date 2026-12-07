package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Méthodes dérivées Spring Data JPA : aucune requête JPQL, aucune requête SQL native.
 * Spring construit la requête à partir du NOM de la méthode.
 */
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ---- Partie I : recherches simples ----
    /** 1 : marque précise (keyword : aucun, égalité par défaut). */
    List<Vehicule> findByMarque(String marque);

    /** 2 : catégorie donnée. */
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    /** 3 : statut (appelée avec DISPONIBLE par le service). */
    List<Vehicule> findByStatut(StatutVehicule statut);

    // ---- Partie II : recherches partielles ----
    /** 5 : marque qui CONTIENT une chaîne (LIKE %x%), sans tenir compte de la casse. */
    List<Vehicule> findByMarqueContainingIgnoreCase(String texte);

    /** 6 : modèle qui COMMENCE par une chaîne (LIKE x%). */
    List<Vehicule> findByModeleStartingWithIgnoreCase(String prefixe);

    // ---- Partie III : comparaisons numériques ----
    /** 8 : tarif > valeur. */
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    /** 9 : tarif < valeur. */
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    /** 10 : tarif >= valeur. */
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // ---- Partie IV : combinaisons de critères ----
    /** 11 : marque ET statut. */
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    /** 12 : catégorie A OU catégorie B (ex. SUV ou BERLINE). */
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    /** 13 : marque ET tarif < valeur. */
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // ---- Partie VI : tris ----
    /** 17 : véhicules d'un statut, triés par tarif croissant. */
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    /** 18 : tous les véhicules, triés par tarif décroissant. */
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // ---- Bonus : Optional (au plus un résultat, l'immatriculation est unique) ----
    Optional<Vehicule> findByImmatriculation(String immatriculation);
}
