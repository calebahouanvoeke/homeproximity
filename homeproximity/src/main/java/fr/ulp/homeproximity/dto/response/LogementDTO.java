// LogementDTO.java
package fr.ulp.homeproximity.dto.response;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class LogementDTO {
    private Long id;
    private String titre;
    private Double prix;
    private Double surface;
    private Integer nbPieces;
    private String zone;
    private String typeBien;
    private String region;
    private String ville;
    private String adresse;
    private Double longitude;
    private Double latitude;
    private String exterieur;
    private Integer niveauBruit;
    private String description;
    private LocalDateTime dateCreation;
    private VendeurSimpleDTO vendeur;
    private List<String> photosUrls;
    private List<ProximiteDTO> proximites;
    private Boolean estFavori; // Pour un acheteur connecté


    public Long getId() {
        return id;
    }

    public LogementDTO setId(Long id) {
        this.id = id;
        return this;
    }

    public String getTitre() {
        return titre;
    }

    public LogementDTO setTitre(String titre) {
        this.titre = titre;
        return this;
    }

    public Double getPrix() {
        return prix;
    }

    public LogementDTO setPrix(Double prix) {
        this.prix = prix;
        return this;
    }

    public Double getSurface() {
        return surface;
    }

    public LogementDTO setSurface(Double surface) {
        this.surface = surface;
        return this;
    }

    public Integer getNbPieces() {
        return nbPieces;
    }

    public LogementDTO setNbPieces(Integer nbPieces) {
        this.nbPieces = nbPieces;
        return this;
    }

    public String getZone() {
        return zone;
    }

    public LogementDTO setZone(String zone) {
        this.zone = zone;
        return this;
    }

    public String getTypeBien() {
        return typeBien;
    }

    public LogementDTO setTypeBien(String typeBien) {
        this.typeBien = typeBien;
        return this;
    }

    public String getRegion() {
        return region;
    }

    public LogementDTO setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getVille() {
        return ville;
    }

    public LogementDTO setVille(String ville) {
        this.ville = ville;
        return this;
    }

    public String getAdresse() {
        return adresse;
    }

    public LogementDTO setAdresse(String adresse) {
        this.adresse = adresse;
        return this;
    }

    public Double getLongitude() {
        return longitude;
    }

    public LogementDTO setLongitude(Double longitude) {
        this.longitude = longitude;
        return this;
    }

    public Double getLatitude() {
        return latitude;
    }

    public LogementDTO setLatitude(Double latitude) {
        this.latitude = latitude;
        return this;
    }

    public String getExterieur() {
        return exterieur;
    }

    public LogementDTO setExterieur(String exterieur) {
        this.exterieur = exterieur;
        return this;
    }

    public Integer getNiveauBruit() {
        return niveauBruit;
    }

    public LogementDTO setNiveauBruit(Integer niveauBruit) {
        this.niveauBruit = niveauBruit;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public LogementDTO setDescription(String description) {
        this.description = description;
        return this;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public LogementDTO setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
        return this;
    }

    public VendeurSimpleDTO getVendeur() {
        return vendeur;
    }

    public LogementDTO setVendeur(VendeurSimpleDTO vendeur) {
        this.vendeur = vendeur;
        return this;
    }

    public List<String> getPhotosUrls() {
        return photosUrls;
    }

    public LogementDTO setPhotosUrls(List<String> photosUrls) {
        this.photosUrls = photosUrls;
        return this;
    }

    public List<ProximiteDTO> getProximites() {
        return proximites;
    }

    public LogementDTO setProximites(List<ProximiteDTO> proximites) {
        this.proximites = proximites;
        return this;
    }

    public Boolean getEstFavori() {
        return estFavori;
    }

    public LogementDTO setEstFavori(Boolean estFavori) {
        this.estFavori = estFavori;
        return this;
    }
}

