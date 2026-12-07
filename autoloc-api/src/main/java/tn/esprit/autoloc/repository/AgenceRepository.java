package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.Agence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    /** 4 : agences d'une ville. */
    List<Agence> findByVille(String ville);

    /** 7 : agences dont le nom SE TERMINE par une chaîne (LIKE %x). */
    List<Agence> findByNomEndingWithIgnoreCase(String suffixe);
}
