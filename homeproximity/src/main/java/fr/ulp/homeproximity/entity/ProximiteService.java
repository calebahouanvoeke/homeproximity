package fr.ulp.homeproximity.entity;

import fr.ulp.homeproximity.enums.TypeService;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "proximite_services")
 @NoArgsConstructor @AllArgsConstructor
public class ProximiteService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "logement_id", nullable = false)
    private Logement logement;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeService typeService; // ECOLE, COMMERCE, SANTE, TRANSPORT, METRO

    @Column(nullable = false)
    private Double distance; // en mètres

    @Column(length = 200)
    private String nomService; // Ex: "École primaire Jean Jaurès"


    public Long getId() {
        return id;
    }

    public ProximiteService setId(Long id) {
        this.id = id;
        return this;
    }

    public Logement getLogement() {
        return logement;
    }

    public ProximiteService setLogement(Logement logement) {
        this.logement = logement;
        return this;
    }

    public TypeService getTypeService() {
        return typeService;
    }

    public ProximiteService setTypeService(TypeService typeService) {
        this.typeService = typeService;
        return this;
    }

    public Double getDistance() {
        return distance;
    }

    public ProximiteService setDistance(Double distance) {
        this.distance = distance;
        return this;
    }

    public String getNomService() {
        return nomService;
    }

    public ProximiteService setNomService(String nomService) {
        this.nomService = nomService;
        return this;
    }
}