package fr.ulp.homeproximity.enums;

public enum TypeZone {
    CENTRE_VILLE("Centre-ville"),
    HORS_VILLE("Hors ville"),
    PERIURBAIN("Périurbain");

    private String libelle;

    TypeZone(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
