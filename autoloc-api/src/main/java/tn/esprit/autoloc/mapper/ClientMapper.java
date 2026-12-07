package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientMapper extends EntityMapper<Client, ClientDTO> {

    @Override
    @Mapping(target = "dateInscription", source = "dateInscription", dateFormat = "dd/MM/yyyy")
    ClientDTO toDto(Client client);
}
