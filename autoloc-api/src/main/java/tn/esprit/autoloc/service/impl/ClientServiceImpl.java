package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientDTO;
import tn.esprit.autoloc.mapper.ClientMapper;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.service.AbstractCrudService;
import tn.esprit.autoloc.service.ClientService;
import org.springframework.stereotype.Service;

@Service
public class ClientServiceImpl extends AbstractCrudService<Client, ClientDTO, Long> implements ClientService {

    public ClientServiceImpl(ClientRepository clientRepository, ClientMapper clientMapper) {
        super(clientRepository, clientMapper, "Client");
    }

    @Override
    protected void assignId(Client client, Long id) {
        client.setIdClient(id);
    }
}
