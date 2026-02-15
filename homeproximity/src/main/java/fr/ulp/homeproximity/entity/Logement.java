package fr.ulp.homeproximity.entity;

import fr.ulp.homeproximity.enums.TypeBien;
import fr.ulp.homeproximity.enums.TypeExterieur;
import fr.ulp.homeproximity.enums.TypeZone;
import jakarta.persistence.*;
import lombok.*;
import org.locationtech.jts.geom.Point;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "logements")
@NoArgsConstructor @AllArgsConstructor
public class Logement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titre;

    @Column(nullable = false)
    private Double prix;

    @Column(nullable = false)
    private Double surface;

    @Column(nullable = false)
    private Integer nbPieces; // Pour appartement/maison (T2=2, T3=3, etc.)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeZone zone; // CENTRE_VILLE, HORS_VILLE, PERIURBAIN

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeBien typeBien; // APPARTEMENT, MAISON, STUDIO

    @Column(length = 100)
    private String region;

    @Column(length = 100)
    private String ville;

    @Column(length = 200)
    private String adresse;

    @Column(name = "code_postal", length = 10)
    private String codePostal;

    // Coordonnées géographiques (PostGIS)
    @Column(columnDefinition = "geometry(Point,4326)")
    private Point coordonnees; // longitude, latitude

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private TypeExterieur exterieur; // BALCON, TERRASSE, JARDIN, AUCUN

    @Column(name = "niveau_bruit")
    private Integer niveauBruit; // En dB (0-100)

    @Column(length = 2000)
    private String description;

    @Column(name = "date_creation")
    private LocalDateTime dateCreation = LocalDateTime.now();

    @Column(name = "actif")
    private Boolean actif = true;

    @ManyToOne
    @JoinColumn(name = "vendeur_id", nullable = false)
    private Utilisateur vendeur;

    @OneToMany(mappedBy = "logement", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PhotoLogement> photos;

    @OneToMany(mappedBy = "logement", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProximiteService> proximites;

    @OneToMany(mappedBy = "logement")
    private List<Favori> favoris;


    public Long getId() {
        return id;
    }

    public Logement setId(Long id) {
        this.id = id;
        return this;
    }

    public String getTitre() {
        return titre;
    }

    public Logement setTitre(String titre) {
        this.titre = titre;
        return this;
    }

    public Double getPrix() {
        return prix;
    }

    public Logement setPrix(Double prix) {
        this.prix = prix;
        return this;
    }

    public Double getSurface() {
        return surface;
    }

    public Logement setSurface(Double surface) {
        this.surface = surface;
        return this;
    }

    public Integer getNbPieces() {
        return nbPieces;
    }

    public Logement setNbPieces(Integer nbPieces) {
        this.nbPieces = nbPieces;
        return this;
    }

    public TypeZone getZone() {
        return zone;
    }

    public Logement setZone(TypeZone zone) {
        this.zone = zone;
        return this;
    }

    public TypeBien getTypeBien() {
        return typeBien;
    }

    public Logement setTypeBien(TypeBien typeBien) {
        this.typeBien = typeBien;
        return this;
    }

    public String getRegion() {
        return region;
    }

    public Logement setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getVille() {
        return ville;
    }

    public Logement setVille(String ville) {
        this.ville = ville;
        return this;
    }

    public String getAdresse() {
        return adresse;
    }

    public Logement setAdresse(String adresse) {
        this.adresse = adresse;
        return this;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public Logement setCodePostal(String codePostal) {
        this.codePostal = codePostal;
        return this;
    }

    public Point getCoordonnees() {
        return coordonnees;
    }

    public Logement setCoordonnees(Point coordonnees) {
        this.coordonnees = coordonnees;
        return this;
    }

    public TypeExterieur getExterieur() {
        return exterieur;
    }

    public Logement setExterieur(TypeExterieur exterieur) {
        this.exterieur = exterieur;
        return this;
    }

    public Integer getNiveauBruit() {
        return niveauBruit;
    }

    public Logement setNiveauBruit(Integer niveauBruit) {
        this.niveauBruit = niveauBruit;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Logement setDescription(String description) {
        this.description = description;
        return this;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public Logement setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
        return this;
    }

    public Boolean getActif() {
        return actif;
    }

    public Logement setActif(Boolean actif) {
        this.actif = actif;
        return this;
    }

    public Utilisateur getVendeur() {
        return vendeur;
    }

    public Logement setVendeur(Utilisateur vendeur) {
        this.vendeur = vendeur;
        return this;
    }

    public List<PhotoLogement> getPhotos() {
        return photos;
    }

    public Logement setPhotos(List<PhotoLogement> photos) {
        this.photos = photos;
        return this;
    }

    public List<ProximiteService> getProximites() {
        return proximites;
    }

    public Logement setProximites(List<ProximiteService> proximites) {
        this.proximites = proximites;
        return this;
    }

    public List<Favori> getFavoris() {
        return favoris;
    }

    public Logement setFavoris(List<Favori> favoris) {
        this.favoris = favoris;
        return this;
    }
}