package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.mapper.ContratMapper;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.service.AbstractCrudService;
import tn.esprit.autoloc.service.ContratService;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class ContratServiceImpl extends AbstractCrudService<Contrat, ContratDTO, Long> implements ContratService {

    public ContratServiceImpl(ContratRepository contratRepository, ContratMapper contratMapper) {
        super(contratRepository, contratMapper, "Contrat");
    }

    @Override
    protected void assignId(Contrat contrat, Long id) {
        contrat.setIdContrat(id);
    }

    @Override
    protected void validate(Contrat contrat) {
        if (contrat.getMontantTotal() == null
                || contrat.getMontantTotal().compareTo(BigDecimal.ZERO) < 0) {
            throw new BadRequestException("Le montant total ne peut pas être négatif");
        }
    }
}
