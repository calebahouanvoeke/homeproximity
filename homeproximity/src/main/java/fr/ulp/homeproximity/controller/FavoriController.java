package fr.ulp.homeproximity.controller;

import fr.ulp.homeproximity.dto.response.LogementDTO;
import fr.ulp.homeproximity.service.FavoriService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favoris")
@CrossOrigin(origins = "http://localhost:4200")
public class FavoriController {

    private final FavoriService favoriService;

    public FavoriController(FavoriService favoriService) {
        this.favoriService = favoriService;
    }

    @PostMapping("/ajouter/{logementId}")
    public ResponseEntity<Void> ajouter(
            @PathVariable Long logementId,
            @RequestHeader("X-User-Id") Long acheteurId
    ) {
        favoriService.ajouterFavori(acheteurId, logementId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/retirer/{logementId}")
    public ResponseEntity<Void> retirer(
            @PathVariable Long logementId,
            @RequestHeader("X-User-Id") Long acheteurId
    ) {
        favoriService.retirerFavori(acheteurId, logementId);
        return ResponseEntity.noContent().build();
    }


    @GetMapping
    public ResponseEntity<List<LogementDTO>> mesFavoris(
            @RequestHeader("X-User-Id") Long acheteurId
    ) {
        return ResponseEntity.ok(favoriService.getFavoris(acheteurId));
    }


}