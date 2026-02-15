package fr.ulp.homeproximity.enums;

public enum TypeBien {
    APPARTEMENT("Appartement"),
    MAISON("Maison"),
    STUDIO("Studio");

    private String libelle;

    TypeBien(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}