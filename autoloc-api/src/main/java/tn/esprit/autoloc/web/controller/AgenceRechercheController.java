package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.service.AgenceRechercheService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recherche/agences")
@Tag(name = "Recherche - Agences", description = "Méthodes dérivées Spring Data JPA (Keywords)")
public class AgenceRechercheController {

    private final AgenceRechercheService service;

    public AgenceRechercheController(AgenceRechercheService service) {
        this.service = service;
    }

    @GetMapping("/ville")
    @Operation(summary = "[4] Agences d'une ville", description = "Repository : findByVille")
    public List<AgenceDTO> parVille(@Parameter(description = "Ex : Tunis") @RequestParam String ville) {
        return service.parVille(ville);
    }

    @GetMapping("/nom-se-termine-par")
    @Operation(summary = "[7] Agences dont le nom se termine par une chaîne",
            description = "Keyword : EndingWithIgnoreCase (LIKE %x)")
    public List<AgenceDTO> nomSeTerminePar(@Parameter(description = "Ex : Sfax") @RequestParam String suffixe) {
        return service.nomSeTerminePar(suffixe);
    }
}
