package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.service.AbstractCrudService;
import tn.esprit.autoloc.service.AgenceService;
import org.springframework.stereotype.Service;

@Service
public class AgenceServiceImpl extends AbstractCrudService<Agence, AgenceDTO, Long> implements AgenceService {

    public AgenceServiceImpl(AgenceRepository agenceRepository, AgenceMapper agenceMapper) {
        super(agenceRepository, agenceMapper, "Agence");
    }

    @Override
    protected void assignId(Agence agence, Long id) {
        agence.setIdAgence(id);
    }
}
