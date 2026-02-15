package fr.ulp.homeproximity.enums;

public enum TypeExterieur {
    BALCON("Balcon"),
    TERRASSE("Terrasse"),
    JARDIN("Jardin"),
    AUCUN("Aucun");

    private String libelle;

    TypeExterieur(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
