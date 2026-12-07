package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.service.ReservationRechercheService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/recherche/reservations")
@Tag(name = "Recherche - Réservations", description = "Méthodes dérivées Spring Data JPA (Keywords)")
public class ReservationRechercheController {

    private final ReservationRechercheService service;

    public ReservationRechercheController(ReservationRechercheService service) {
        this.service = service;
    }

    @GetMapping("/debut-apres")
    @Operation(summary = "[14] Réservations dont le début est postérieur à une date", description = "Keyword : After (>)")
    public List<ReservationDTO> debutApres(
            @Parameter(description = "Format AAAA-MM-JJ, ex : 2026-11-01")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.debutApres(date);
    }

    @GetMapping("/fin-avant")
    @Operation(summary = "[15] Réservations dont la fin est antérieure à une date", description = "Keyword : Before (<)")
    public List<ReservationDTO> finAvant(
            @Parameter(description = "Format AAAA-MM-JJ, ex : 2026-12-01")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.finAvant(date);
    }
}
