package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /** 14 : date de début POSTÉRIEURE à une date (dateDebut > date). */
    List<Reservation> findByDateDebutAfter(LocalDate date);

    /** 15 : date de fin ANTÉRIEURE à une date (dateFin < date). */
    List<Reservation> findByDateFinBefore(LocalDate date);
}
