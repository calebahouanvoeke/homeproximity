package fr.ulp.homeproximity.entity;

import fr.ulp.homeproximity.enums.TypeUtilisateur;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "utilisateurs")
@NoArgsConstructor @AllArgsConstructor
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String prenom;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(length = 20)
    private String telephone;

    @Column(nullable = false)
    private String motDePasse;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TypeUtilisateur type; // ACHETEUR, VENDEUR, AGENCE

    @Column(name = "date_creation")
    private LocalDateTime dateCreation = LocalDateTime.now();

    @Column(name = "actif")
    private Boolean actif = true;

    @OneToMany(mappedBy = "acheteur", cascade = CascadeType.ALL)
    private List<Favori> favoris;

    @OneToMany(mappedBy = "vendeur")
    private List<Logement> logements;

    @OneToMany(mappedBy = "expediteur")
    private List<Message> messagesEnvoyes;

    @OneToMany(mappedBy = "destinataire")
    private List<Message> messagesRecus;


    public Long getId() {
        return id;
    }

    public Utilisateur setId(Long id) {
        this.id = id;
        return this;
    }

    public String getPrenom() {
        return prenom;
    }

    public Utilisateur setPrenom(String prenom) {
        this.prenom = prenom;
        return this;
    }

    public String getNom() {
        return nom;
    }

    public Utilisateur setNom(String nom) {
        this.nom = nom;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public Utilisateur setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getTelephone() {
        return telephone;
    }

    public Utilisateur setTelephone(String telephone) {
        this.telephone = telephone;
        return this;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public Utilisateur setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
        return this;
    }

    public TypeUtilisateur getType() {
        return type;
    }

    public Utilisateur setType(TypeUtilisateur type) {
        this.type = type;
        return this;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public Utilisateur setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
        return this;
    }

    public Boolean getActif() {
        return actif;
    }

    public Utilisateur setActif(Boolean actif) {
        this.actif = actif;
        return this;
    }

    public List<Favori> getFavoris() {
        return favoris;
    }

    public Utilisateur setFavoris(List<Favori> favoris) {
        this.favoris = favoris;
        return this;
    }

    public List<Logement> getLogements() {
        return logements;
    }

    public Utilisateur setLogements(List<Logement> logements) {
        this.logements = logements;
        return this;
    }

    public List<Message> getMessagesEnvoyes() {
        return messagesEnvoyes;
    }

    public Utilisateur setMessagesEnvoyes(List<Message> messagesEnvoyes) {
        this.messagesEnvoyes = messagesEnvoyes;
        return this;
    }

    public List<Message> getMessagesRecus() {
        return messagesRecus;
    }

    public Utilisateur setMessagesRecus(List<Message> messagesRecus) {
        this.messagesRecus = messagesRecus;
        return this;
    }
}