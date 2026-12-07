package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.service.VehiculeRechercheService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/** La conversion en DTO se fait dans la transaction (relations LAZY chargées au bon moment). */
@Service
@Transactional(readOnly = true)
public class VehiculeRechercheServiceImpl implements VehiculeRechercheService {

    private final VehiculeRepository vehiculeRepository;
    private final VehiculeMapper vehiculeMapper;

    public VehiculeRechercheServiceImpl(VehiculeRepository vehiculeRepository, VehiculeMapper vehiculeMapper) {
        this.vehiculeRepository = vehiculeRepository;
        this.vehiculeMapper = vehiculeMapper;
    }

    private List<VehiculeDTO> toDtos(List<Vehicule> vehicules) {
        return vehicules.stream().map(vehiculeMapper::toDto).toList();
    }

    @Override
    public List<VehiculeDTO> parMarque(String marque) {
        return toDtos(vehiculeRepository.findByMarque(marque));
    }

    @Override
    public List<VehiculeDTO> parCategorie(CategorieVehicule categorie) {
        return toDtos(vehiculeRepository.findByCategorie(categorie));
    }

    @Override
    public List<VehiculeDTO> disponibles() {
        return toDtos(vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE));
    }

    @Override
    public List<VehiculeDTO> marqueContient(String texte) {
        return toDtos(vehiculeRepository.findByMarqueContainingIgnoreCase(texte));
    }

    @Override
    public List<VehiculeDTO> modeleCommencePar(String prefixe) {
        return toDtos(vehiculeRepository.findByModeleStartingWithIgnoreCase(prefixe));
    }

    @Override
    public List<VehiculeDTO> tarifSuperieurA(BigDecimal tarif) {
        return toDtos(vehiculeRepository.findByTarifJournalierGreaterThan(tarif));
    }

    @Override
    public List<VehiculeDTO> tarifInferieurA(BigDecimal tarif) {
        return toDtos(vehiculeRepository.findByTarifJournalierLessThan(tarif));
    }

    @Override
    public List<VehiculeDTO> tarifSuperieurOuEgalA(BigDecimal tarif) {
        return toDtos(vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif));
    }

    @Override
    public List<VehiculeDTO> parMarqueEtStatut(String marque, StatutVehicule statut) {
        return toDtos(vehiculeRepository.findByMarqueAndStatut(marque, statut));
    }

    @Override
    public List<VehiculeDTO> parCategorieOuCategorie(CategorieVehicule c1, CategorieVehicule c2) {
        return toDtos(vehiculeRepository.findByCategorieOrCategorie(c1, c2));
    }

    @Override
    public List<VehiculeDTO> parMarqueEtTarifInferieurA(String marque, BigDecimal tarif) {
        return toDtos(vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif));
    }

    @Override
    public List<VehiculeDTO> disponiblesTriesParTarifCroissant() {
        return toDtos(vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE));
    }

    @Override
    public List<VehiculeDTO> tousTriesParTarifDecroissant() {
        return toDtos(vehiculeRepository.findAllByOrderByTarifJournalierDesc());
    }

    @Override
    public VehiculeDTO parImmatriculation(String immatriculation) {
        return vehiculeRepository.findByImmatriculation(immatriculation)
                .map(vehiculeMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aucun véhicule avec l'immatriculation " + immatriculation));
    }
}
