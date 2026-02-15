package fr.ulp.homeproximity.entity;

import fr.ulp.homeproximity.enums.TypePhoto;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "photos_logement")
@NoArgsConstructor @AllArgsConstructor
public class PhotoLogement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "logement_id", nullable = false)
    private Logement logement;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypePhoto type; // FACADE, CUISINE, SALON, CHAMBRE, SALLE_BAIN, EXTERIEUR

    @Column(nullable = false, length = 500)
    private String url; // Chemin du fichier ou URL

    @Column(name = "ordre_affichage")
    private Integer ordre;

    @Column(length = 200)
    private String description;


    public Long getId() {
        return id;
    }

    public PhotoLogement setId(Long id) {
        this.id = id;
        return this;
    }

    public Logement getLogement() {
        return logement;
    }

    public PhotoLogement setLogement(Logement logement) {
        this.logement = logement;
        return this;
    }

    public TypePhoto getType() {
        return type;
    }

    public PhotoLogement setType(TypePhoto type) {
        this.type = type;
        return this;
    }

    public String getUrl() {
        return url;
    }

    public PhotoLogement setUrl(String url) {
        this.url = url;
        return this;
    }

    public Integer getOrdre() {
        return ordre;
    }

    public PhotoLogement setOrdre(Integer ordre) {
        this.ordre = ordre;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public PhotoLogement setDescription(String description) {
        this.description = description;
        return this;
    }
}