package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.exception.ErrorResponse;
import tn.esprit.autoloc.service.MaintenanceRechercheService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/recherche/maintenances")
@Tag(name = "Recherche - Maintenances", description = "Méthodes dérivées Spring Data JPA (Keywords)")
public class MaintenanceRechercheController {

    private final MaintenanceRechercheService service;

    public MaintenanceRechercheController(MaintenanceRechercheService service) {
        this.service = service;
    }

    @GetMapping("/fin-entre")
    @Operation(summary = "[16] Maintenances dont la fin est comprise entre deux dates",
            description = "Keyword : Between (bornes incluses)")
    @ApiResponse(responseCode = "400", description = "Période invalide",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public List<MaintenanceDTO> finEntre(
            @Parameter(description = "Ex : 2026-11-01")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @Parameter(description = "Ex : 2026-11-30")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return service.finEntre(debut, fin);
    }
}
