// AuthResponse.java
package fr.ulp.homeproximity.dto.response;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String email;
    private String prenom;
    private String nom;
    private String typeUtilisateur;

    public String getToken() {
        return token;
    }

    public AuthResponse setToken(String token) {
        this.token = token;
        return this;
    }

    public String getType() {
        return type;
    }

    public AuthResponse setType(String type) {
        this.type = type;
        return this;
    }

    public Long getId() {
        return id;
    }

    public AuthResponse setId(Long id) {
        this.id = id;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public AuthResponse setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getPrenom() {
        return prenom;
    }

    public AuthResponse setPrenom(String prenom) {
        this.prenom = prenom;
        return this;
    }

    public String getNom() {
        return nom;
    }

    public AuthResponse setNom(String nom) {
        this.nom = nom;
        return this;
    }

    public String getTypeUtilisateur() {
        return typeUtilisateur;
    }

    public AuthResponse setTypeUtilisateur(String typeUtilisateur) {
        this.typeUtilisateur = typeUtilisateur;
        return this;
    }
}