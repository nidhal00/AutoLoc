package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AgenceMapper extends EntityMapper<Agence, AgenceDTO> {

    @Override
    AgenceDTO toDto(Agence agence);
}
