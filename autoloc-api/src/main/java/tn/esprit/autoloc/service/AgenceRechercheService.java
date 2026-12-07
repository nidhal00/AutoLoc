package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.AgenceDTO;

import java.util.List;

public interface AgenceRechercheService {

    List<AgenceDTO> parVille(String ville);                    // 4

    List<AgenceDTO> nomSeTerminePar(String suffixe);           // 7
}
