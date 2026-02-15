// LogementCreateDTO.java
package fr.ulp.homeproximity.dto.request;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.util.List;

@Data
public class LogementCreateDTO {

    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 200)
    private String titre;

    @NotNull(message = "Le prix est obligatoire")
    @Positive(message = "Le prix doit être positif")
    private Double prix;

    @NotNull(message = "La surface est obligatoire")
    @Positive(message = "La surface doit être positive")
    private Double surface;

    @NotNull(message = "Le nombre de pièces est obligatoire")
    @Min(value = 1, message = "Le nombre de pièces doit être au moins 1")
    private Integer nbPieces;

    @NotBlank(message = "La zone est obligatoire")
    private String zone;

    @NotBlank(message = "Le type de bien est obligatoire")
    private String typeBien;

    @NotBlank(message = "La région est obligatoire")
    private String region;

    @NotBlank(message = "La ville est obligatoire")
    private String ville;

    private String adresse;
    private String codePostal;

    @NotNull(message = "La longitude est obligatoire")
    private Double longitude;

    @NotNull(message = "La latitude est obligatoire")
    private Double latitude;

    private String exterieur;

    @Min(value = 0, message = "Le niveau de bruit ne peut être négatif")
    @Max(value = 100, message = "Le niveau de bruit ne peut dépasser 100")
    private Integer niveauBruit;

    @Size(max = 2000)
    private String description;

    private List<ProximiteServiceDTO> proximites;


    public String getTitre() {
        return titre;
    }

    public LogementCreateDTO setTitre(String titre) {
        this.titre = titre;
        return this;
    }

    public Double getPrix() {
        return prix;
    }

    public LogementCreateDTO setPrix(Double prix) {
        this.prix = prix;
        return this;
    }

    public Double getSurface() {
        return surface;
    }

    public LogementCreateDTO setSurface(Double surface) {
        this.surface = surface;
        return this;
    }

    public Integer getNbPieces() {
        return nbPieces;
    }

    public LogementCreateDTO setNbPieces(Integer nbPieces) {
        this.nbPieces = nbPieces;
        return this;
    }

    public String getZone() {
        return zone;
    }

    public LogementCreateDTO setZone(String zone) {
        this.zone = zone;
        return this;
    }

    public String getTypeBien() {
        return typeBien;
    }

    public LogementCreateDTO setTypeBien(String typeBien) {
        this.typeBien = typeBien;
        return this;
    }

    public String getRegion() {
        return region;
    }

    public LogementCreateDTO setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getVille() {
        return ville;
    }

    public LogementCreateDTO setVille(String ville) {
        this.ville = ville;
        return this;
    }

    public String getAdresse() {
        return adresse;
    }

    public LogementCreateDTO setAdresse(String adresse) {
        this.adresse = adresse;
        return this;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public LogementCreateDTO setCodePostal(String codePostal) {
        this.codePostal = codePostal;
        return this;
    }

    public Double getLongitude() {
        return longitude;
    }

    public LogementCreateDTO setLongitude(Double longitude) {
        this.longitude = longitude;
        return this;
    }

    public Double getLatitude() {
        return latitude;
    }

    public LogementCreateDTO setLatitude(Double latitude) {
        this.latitude = latitude;
        return this;
    }

    public String getExterieur() {
        return exterieur;
    }

    public LogementCreateDTO setExterieur(String exterieur) {
        this.exterieur = exterieur;
        return this;
    }

    public Integer getNiveauBruit() {
        return niveauBruit;
    }

    public LogementCreateDTO setNiveauBruit(Integer niveauBruit) {
        this.niveauBruit = niveauBruit;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public LogementCreateDTO setDescription(String description) {
        this.description = description;
        return this;
    }

    public List<ProximiteServiceDTO> getProximites() {
        return proximites;
    }

    public LogementCreateDTO setProximites(List<ProximiteServiceDTO> proximites) {
        this.proximites = proximites;
        return this;
    }
}

