package fr.ulp.homeproximity.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
 @NoArgsConstructor @AllArgsConstructor
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "expediteur_id", nullable = false)
    private Utilisateur expediteur;

    @ManyToOne
    @JoinColumn(name = "destinataire_id", nullable = false)
    private Utilisateur destinataire;

    @ManyToOne
    @JoinColumn(name = "logement_id")
    private Logement logement; // Logement concerné par la conversation

    @Column(nullable = false, length = 2000)
    private String contenu;

    @Column(name = "date_envoi")
    private LocalDateTime dateEnvoi = LocalDateTime.now();

    @Column(name = "lu")
    private Boolean lu = false;

    public Long getId() {
        return id;
    }

    public Message setId(Long id) {
        this.id = id;
        return this;
    }

    public Utilisateur getExpediteur() {
        return expediteur;
    }

    public Message setExpediteur(Utilisateur expediteur) {
        this.expediteur = expediteur;
        return this;
    }

    public Utilisateur getDestinataire() {
        return destinataire;
    }

    public Message setDestinataire(Utilisateur destinataire) {
        this.destinataire = destinataire;
        return this;
    }

    public Logement getLogement() {
        return logement;
    }

    public Message setLogement(Logement logement) {
        this.logement = logement;
        return this;
    }

    public String getContenu() {
        return contenu;
    }

    public Message setContenu(String contenu) {
        this.contenu = contenu;
        return this;
    }

    public LocalDateTime getDateEnvoi() {
        return dateEnvoi;
    }

    public Message setDateEnvoi(LocalDateTime dateEnvoi) {
        this.dateEnvoi = dateEnvoi;
        return this;
    }

    public Boolean getLu() {
        return lu;
    }

    public Message setLu(Boolean lu) {
        this.lu = lu;
        return this;
    }
}