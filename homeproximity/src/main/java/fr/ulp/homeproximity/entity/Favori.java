package fr.ulp.homeproximity.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "favoris",
        uniqueConstraints = @UniqueConstraint(columnNames = {"acheteur_id", "logement_id"}))
 @NoArgsConstructor @AllArgsConstructor
public class Favori {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "acheteur_id", nullable = false)
    private Utilisateur acheteur;

    @ManyToOne
    @JoinColumn(name = "logement_id", nullable = false)
    private Logement logement;

    @Column(name = "date_ajout")
    private LocalDateTime dateAjout = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public Favori setId(Long id) {
        this.id = id;
        return this;
    }

    public Utilisateur getAcheteur() {
        return acheteur;
    }

    public Favori setAcheteur(Utilisateur acheteur) {
        this.acheteur = acheteur;
        return this;
    }

    public Logement getLogement() {
        return logement;
    }

    public Favori setLogement(Logement logement) {
        this.logement = logement;
        return this;
    }

    public LocalDateTime getDateAjout() {
        return dateAjout;
    }

    public Favori setDateAjout(LocalDateTime dateAjout) {
        this.dateAjout = dateAjout;
        return this;
    }
}