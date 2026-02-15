package fr.ulp.homeproximity.service;

import fr.ulp.homeproximity.dto.request.LoginRequest;
import fr.ulp.homeproximity.dto.request.RegisterRequest;
import fr.ulp.homeproximity.dto.response.AuthResponse;
import fr.ulp.homeproximity.entity.Utilisateur;
import fr.ulp.homeproximity.enums.TypeUtilisateur;
import fr.ulp.homeproximity.exception.BusinessException;
import fr.ulp.homeproximity.repository.UtilisateurRepository;
import fr.ulp.homeproximity.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service

public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public AuthResponse inscription(RegisterRequest request) {
        // Vérifier email unique
        if (utilisateurRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Cet email est déjà utilisé");
        }

        // Vérifier correspondance mots de passe
        if (!request.getMotDePasse().equals(request.getConfirmMotDePasse())) {
            throw new BusinessException("Les mots de passe ne correspondent pas");
        }

        // Créer l'utilisateur
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setPrenom(request.getPrenom());
        utilisateur.setNom(request.getNom());
        utilisateur.setEmail(request.getEmail());
        utilisateur.setTelephone(request.getTelephone());
        utilisateur.setMotDePasse(passwordEncoder.encode(request.getMotDePasse()));
        utilisateur.setType(TypeUtilisateur.valueOf(request.getType()));
        utilisateur.setActif(true);

        Utilisateur saved = utilisateurRepository.save(utilisateur);

        // Générer le token JWT
        String token = jwtUtil.generateToken(saved.getEmail());

        return creerAuthResponse(saved, token);
    }

    public AuthResponse connexion(LoginRequest request) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BusinessException("Email ou mot de passe incorrect"));

        if (!passwordEncoder.matches(request.getMotDePasse(), utilisateur.getMotDePasse())) {
            throw new BusinessException("Email ou mot de passe incorrect");
        }

        if (!utilisateur.getActif()) {
            throw new BusinessException("Votre compte est désactivé");
        }

        String token = jwtUtil.generateToken(utilisateur.getEmail());

        return creerAuthResponse(utilisateur, token);
    }

    private AuthResponse creerAuthResponse(Utilisateur utilisateur, String token) {
        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setId(utilisateur.getId());
        response.setEmail(utilisateur.getEmail());
        response.setPrenom(utilisateur.getPrenom());
        response.setNom(utilisateur.getNom());
        response.setTypeUtilisateur(utilisateur.getType().name());
        return response;
    }
}