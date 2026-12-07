package tn.esprit.autoloc.service.impl;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.exception.BadRequestException;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.service.AbstractCrudService;
import tn.esprit.autoloc.service.ReservationService;
import org.springframework.stereotype.Service;

@Service
public class ReservationServiceImpl extends AbstractCrudService<Reservation, ReservationDTO, Long> implements ReservationService {

    public ReservationServiceImpl(ReservationRepository reservationRepository, ReservationMapper reservationMapper) {
        super(reservationRepository, reservationMapper, "Réservation");
    }

    @Override
    protected void assignId(Reservation reservation, Long id) {
        reservation.setIdReservation(id);
    }

    @Override
    protected void validate(Reservation reservation) {
        if (reservation.getDateDebut() == null || reservation.getDateFin() == null) {
            throw new BadRequestException("Les dates de début et de fin sont obligatoires");
        }
        if (reservation.getDateFin().isBefore(reservation.getDateDebut())) {
            throw new BadRequestException("La date de fin ne peut pas précéder la date de début");
        }
    }
}
