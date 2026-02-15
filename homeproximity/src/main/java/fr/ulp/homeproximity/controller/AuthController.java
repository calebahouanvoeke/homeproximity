package fr.ulp.homeproximity.controller;

import fr.ulp.homeproximity.dto.request.LoginRequest;
import fr.ulp.homeproximity.dto.request.RegisterRequest;
import fr.ulp.homeproximity.dto.response.AuthResponse;
import fr.ulp.homeproximity.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/inscription")
    public ResponseEntity<AuthResponse> inscription(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.inscription(request));
    }

    @PostMapping("/connexion")
    public ResponseEntity<AuthResponse> connexion(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.connexion(request));
    }
}