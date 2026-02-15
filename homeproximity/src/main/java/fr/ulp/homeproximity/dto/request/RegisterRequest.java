
package fr.ulp.homeproximity.dto.request;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class RegisterRequest {

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(max = 100)
    private String prenom;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 100)
    private String nom;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Numéro de téléphone invalide")
    private String telephone;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 8, message = "Le mot de passe doit contenir au moins 8 caractères")
    private String motDePasse;

    @NotBlank(message = "Veuillez confirmer le mot de passe")
    private String confirmMotDePasse;

    @NotBlank(message = "Le type d'utilisateur est obligatoire")
    private String type; // ACHETEUR, VENDEUR, AGENCE


    public String getPrenom() {
        return prenom;
    }

    public RegisterRequest setPrenom(String prenom) {
        this.prenom = prenom;
        return this;
    }

    public String getNom() {
        return nom;
    }

    public RegisterRequest setNom(String nom) {
        this.nom = nom;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public RegisterRequest setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getTelephone() {
        return telephone;
    }

    public RegisterRequest setTelephone(String telephone) {
        this.telephone = telephone;
        return this;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public RegisterRequest setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
        return this;
    }

    public String getConfirmMotDePasse() {
        return confirmMotDePasse;
    }

    public RegisterRequest setConfirmMotDePasse(String confirmMotDePasse) {
        this.confirmMotDePasse = confirmMotDePasse;
        return this;
    }

    public String getType() {
        return type;
    }

    public RegisterRequest setType(String type) {
        this.type = type;
        return this;
    }
}