package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.service.AgenceRechercheService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AgenceRechercheServiceImpl implements AgenceRechercheService {

    private final AgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    public AgenceRechercheServiceImpl(AgenceRepository agenceRepository, AgenceMapper agenceMapper) {
        this.agenceRepository = agenceRepository;
        this.agenceMapper = agenceMapper;
    }

    @Override
    public List<AgenceDTO> parVille(String ville) {
        return agenceRepository.findByVille(ville).stream().map(agenceMapper::toDto).toList();
    }

    @Override
    public List<AgenceDTO> nomSeTerminePar(String suffixe) {
        return agenceRepository.findByNomEndingWithIgnoreCase(suffixe).stream().map(agenceMapper::toDto).toList();
    }
}
