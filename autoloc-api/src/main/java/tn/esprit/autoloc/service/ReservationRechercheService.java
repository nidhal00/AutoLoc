package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.ReservationDTO;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRechercheService {

    List<ReservationDTO> debutApres(LocalDate date);           // 14

    List<ReservationDTO> finAvant(LocalDate date);             // 15
}
