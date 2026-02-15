package fr.ulp.homeproximity.dto.response;

import lombok.Data;

@Data
public class ProximiteDTO {
    private String typeService;
    private Double distance;
    private String nomService;


    public String getTypeService() {
        return typeService;
    }

    public ProximiteDTO setTypeService(String typeService) {
        this.typeService = typeService;
        return this;
    }

    public Double getDistance() {
        return distance;
    }

    public ProximiteDTO setDistance(Double distance) {
        this.distance = distance;
        return this;
    }

    public String getNomService() {
        return nomService;
    }

    public ProximiteDTO setNomService(String nomService) {
        this.nomService = nomService;
        return this;
    }
}
