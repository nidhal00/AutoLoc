package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import tn.esprit.autoloc.mapper.EquipementMapper;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.service.AbstractCrudService;
import tn.esprit.autoloc.service.EquipementService;
import org.springframework.stereotype.Service;

@Service
public class EquipementServiceImpl extends AbstractCrudService<Equipement, EquipementDTO, Long> implements EquipementService {

    public EquipementServiceImpl(EquipementRepository equipementRepository, EquipementMapper equipementMapper) {
        super(equipementRepository, equipementMapper, "Équipement");
    }

    @Override
    protected void assignId(Equipement equipement, Long id) {
        equipement.setIdEquipement(id);
    }
}
