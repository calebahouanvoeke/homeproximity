package fr.ulp.homeproximity.dto.response;

import lombok.Data;

@Data
public class VendeurSimpleDTO {
    private Long id;
    private String prenom;
    private String nom;
    private String email;
    private String telephone;
    private String type;


    public Long getId() {
        return id;
    }

    public VendeurSimpleDTO setId(Long id) {
        this.id = id;
        return this;
    }

    public String getPrenom() {
        return prenom;
    }

    public VendeurSimpleDTO setPrenom(String prenom) {
        this.prenom = prenom;
        return this;
    }

    public String getNom() {
        return nom;
    }

    public VendeurSimpleDTO setNom(String nom) {
        this.nom = nom;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public VendeurSimpleDTO setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getTelephone() {
        return telephone;
    }

    public VendeurSimpleDTO setTelephone(String telephone) {
        this.telephone = telephone;
        return this;
    }

    public String getType() {
        return type;
    }

    public VendeurSimpleDTO setType(String type) {
        this.type = type;
        return this;
    }
}
