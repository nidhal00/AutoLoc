package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    /** 16 : date de fin comprise entre deux dates (bornes incluses). */
    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);
}
