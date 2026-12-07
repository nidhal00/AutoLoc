package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.service.ReservationRechercheService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReservationRechercheServiceImpl implements ReservationRechercheService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    public ReservationRechercheServiceImpl(ReservationRepository reservationRepository,
                                           ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.reservationMapper = reservationMapper;
    }

    @Override
    public List<ReservationDTO> debutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date).stream().map(reservationMapper::toDto).toList();
    }

    @Override
    public List<ReservationDTO> finAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date).stream().map(reservationMapper::toDto).toList();
    }
}
