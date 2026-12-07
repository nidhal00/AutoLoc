package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ContratMapper extends EntityMapper<Contrat, ContratDTO> {

    @Override
    @Mapping(target = "idReservation", source = "reservation.idReservation")
    ContratDTO toDto(Contrat contrat);
}
