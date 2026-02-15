
package fr.ulp.homeproximity.dto.request;

import lombok.Data;
import java.util.List;

@Data
public class CriteresRechercheDTO {
    private Double budgetMax;
    private String zone; // CENTRE_VILLE, HORS_VILLE, PERIURBAIN
    private String typeBien; // APPARTEMENT, MAISON, STUDIO
    private List<Integer> nbPieces; // [2, 3, 4, 5] pour T2, T3, etc.
    private List<String> exterieur; // [BALCON, TERRASSE, JARDIN]
    private List<String> servicesProximite; // [ECOLE, COMMERCE, SANTE, etc.]
    private Double rayon; // en mètres (2000 pour 2km)

    public Double getBudgetMax() {
        return budgetMax;
    }

    public CriteresRechercheDTO setBudgetMax(Double budgetMax) {
        this.budgetMax = budgetMax;
        return this;
    }

    public String getZone() {
        return zone;
    }

    public CriteresRechercheDTO setZone(String zone) {
        this.zone = zone;
        return this;
    }

    public String getTypeBien() {
        return typeBien;
    }

    public CriteresRechercheDTO setTypeBien(String typeBien) {
        this.typeBien = typeBien;
        return this;
    }

    public List<Integer> getNbPieces() {
        return nbPieces;
    }

    public CriteresRechercheDTO setNbPieces(List<Integer> nbPieces) {
        this.nbPieces = nbPieces;
        return this;
    }

    public List<String> getExterieur() {
        return exterieur;
    }

    public CriteresRechercheDTO setExterieur(List<String> exterieur) {
        this.exterieur = exterieur;
        return this;
    }

    public List<String> getServicesProximite() {
        return servicesProximite;
    }

    public CriteresRechercheDTO setServicesProximite(List<String> servicesProximite) {
        this.servicesProximite = servicesProximite;
        return this;
    }

    public Double getRayon() {
        return rayon;
    }

    public CriteresRechercheDTO setRayon(Double rayon) {
        this.rayon = rayon;
        return this;
    }
}