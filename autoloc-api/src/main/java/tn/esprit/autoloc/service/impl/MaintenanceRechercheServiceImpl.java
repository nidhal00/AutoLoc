package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.service.MaintenanceRechercheService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class MaintenanceRechercheServiceImpl implements MaintenanceRechercheService {

    private final MaintenanceRepository maintenanceRepository;
    private final MaintenanceMapper maintenanceMapper;

    public MaintenanceRechercheServiceImpl(MaintenanceRepository maintenanceRepository,
                                           MaintenanceMapper maintenanceMapper) {
        this.maintenanceRepository = maintenanceRepository;
        this.maintenanceMapper = maintenanceMapper;
    }

    @Override
    public List<MaintenanceDTO> finEntre(LocalDate debut, LocalDate fin) {
        if (fin.isBefore(debut)) {
            throw new BadRequestException("La date de fin de la période ne peut pas précéder la date de début");
        }
        return maintenanceRepository.findByDateFinBetween(debut, fin).stream().map(maintenanceMapper::toDto).toList();
    }
}
