package fr.ulp.homeproximity.enums;

public enum TypeService {
    ECOLE("École"),
    COMMERCE("Commerce"),
    SANTE("Santé"),
    TRANSPORT("Transport"),
    METRO("Métro");

    private String libelle;

    TypeService(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}