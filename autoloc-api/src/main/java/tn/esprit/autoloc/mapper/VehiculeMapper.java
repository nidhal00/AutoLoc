package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = EquipementMapper.class)
public interface VehiculeMapper extends EntityMapper<Vehicule, VehiculeDTO> {

    @Override
    @Mapping(target = "idAgence", source = "agence.idAgence")
    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeDTO toDto(Vehicule vehicule);
}
