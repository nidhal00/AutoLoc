package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.service.AbstractCrudService;
import tn.esprit.autoloc.service.MaintenanceService;
import org.springframework.stereotype.Service;

@Service
public class MaintenanceServiceImpl extends AbstractCrudService<Maintenance, MaintenanceDTO, Long> implements MaintenanceService {

    public MaintenanceServiceImpl(MaintenanceRepository maintenanceRepository, MaintenanceMapper maintenanceMapper) {
        super(maintenanceRepository, maintenanceMapper, "Maintenance");
    }

    @Override
    protected void assignId(Maintenance maintenance, Long id) {
        maintenance.setIdMaintenance(id);
    }

    @Override
    protected void validate(Maintenance maintenance) {
        if (maintenance.getDateFin() != null && maintenance.getDateDebut() != null
                && maintenance.getDateFin().isBefore(maintenance.getDateDebut())) {
            throw new BadRequestException("La date de fin ne peut pas précéder la date de début");
        }
    }
}
