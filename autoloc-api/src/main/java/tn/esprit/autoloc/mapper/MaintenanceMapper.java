package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MaintenanceMapper extends EntityMapper<Maintenance, MaintenanceDTO> {

    @Override
    @Mapping(target = "idVehicule", source = "vehicule.idVehicule")
    @Mapping(target = "immatriculation", source = "vehicule.immatriculation")
    MaintenanceDTO toDto(Maintenance maintenance);
}
