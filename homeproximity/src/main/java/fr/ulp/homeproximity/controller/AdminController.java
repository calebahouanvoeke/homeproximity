package fr.ulp.homeproximity.controller;

import fr.ulp.homeproximity.service.DataGeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {

    private final DataGeneratorService dataGeneratorService;

    public AdminController(DataGeneratorService dataGeneratorService) {
        this.dataGeneratorService = dataGeneratorService;
    }

    @PostMapping("/generer-donnees")
    public ResponseEntity<String> genererDonnees() {
        dataGeneratorService.genererDonneesTest();
        return ResponseEntity.ok("Données de test générées avec succès !");
    }
}