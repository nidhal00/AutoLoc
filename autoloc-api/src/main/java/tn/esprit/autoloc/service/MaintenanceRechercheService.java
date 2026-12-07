package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.MaintenanceDTO;

import java.time.LocalDate;
import java.util.List;

public interface MaintenanceRechercheService {

    List<MaintenanceDTO> finEntre(LocalDate debut, LocalDate fin);   // 16
}
