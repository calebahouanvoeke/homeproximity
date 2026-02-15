package fr.ulp.homeproximity.controller;

import fr.ulp.homeproximity.dto.request.CriteresRechercheDTO;
import fr.ulp.homeproximity.dto.request.LogementCreateDTO;
import fr.ulp.homeproximity.dto.response.LogementDTO;
import fr.ulp.homeproximity.dto.response.RechercheResultatDTO;
import fr.ulp.homeproximity.service.LogementService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logements")
@CrossOrigin(origins = "http://localhost:4200")
public class LogementController {

    private final LogementService logementService;

    public LogementController(LogementService logementService) {
        this.logementService = logementService;
    }

    /**
     * Recherche avec tous les critères
     */
    @PostMapping("/rechercher")
    public ResponseEntity<RechercheResultatDTO> rechercher(
            @RequestBody CriteresRechercheDTO criteres,
            @RequestHeader(value = "X-User-Id", required = false) Long userId
    ) {
        return ResponseEntity.ok(logementService.rechercherLogements(criteres, userId));
    }

    /**
     * Logements par région
     */
    @GetMapping("/region/{region}")
    public ResponseEntity<List<LogementDTO>> parRegion(
            @PathVariable String region,
            @RequestHeader(value = "X-User-Id", required = false) Long userId
    ) {
        return ResponseEntity.ok(logementService.getLogementsParRegion(region, userId));
    }

    /**
     * Détail d'un logement
     */
    @GetMapping("/{id}")
    public ResponseEntity<LogementDTO> getLogement(
            @PathVariable Long id,
            @RequestHeader(value = "X-User-Id", required = false) Long userId
    ) {
        return ResponseEntity.ok(logementService.getLogementById(id, userId));
    }

    /**
     * Créer un logement (Vendeur/Agence)
     */
    @PostMapping
    public ResponseEntity<LogementDTO> creer(
            @Valid @RequestBody LogementCreateDTO dto,
            @RequestHeader("X-User-Id") Long vendeurId
    ) {
        return ResponseEntity.ok(logementService.creerLogement(dto, vendeurId));
    }

    /**
     * Modifier un logement
     */
    @PutMapping("/{id}")
    public ResponseEntity<LogementDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody LogementCreateDTO dto,
            @RequestHeader("X-User-Id") Long vendeurId
    ) {
        return ResponseEntity.ok(logementService.modifierLogement(id, dto, vendeurId));
    }

    /**
     * Supprimer un logement
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long vendeurId
    ) {
        logementService.supprimerLogement(id, vendeurId);
        return ResponseEntity.noContent().build();
    }
}