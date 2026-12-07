package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EquipementMapper extends EntityMapper<Equipement, EquipementDTO> {

    @Override
    EquipementDTO toDto(Equipement equipement);
}
