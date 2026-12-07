package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementDTO;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.mapper.PaiementMapper;
import tn.esprit.autoloc.repository.PaiementRepository;
import tn.esprit.autoloc.service.AbstractCrudService;
import tn.esprit.autoloc.service.PaiementService;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class PaiementServiceImpl extends AbstractCrudService<Paiement, PaiementDTO, Long> implements PaiementService {

    public PaiementServiceImpl(PaiementRepository paiementRepository, PaiementMapper paiementMapper) {
        super(paiementRepository, paiementMapper, "Paiement");
    }

    @Override
    protected void assignId(Paiement paiement, Long id) {
        paiement.setIdPaiement(id);
    }

    @Override
    protected void validate(Paiement paiement) {
        if (paiement.getMontant() == null
                || paiement.getMontant().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Le montant du paiement doit être strictement positif");
        }
    }
}
