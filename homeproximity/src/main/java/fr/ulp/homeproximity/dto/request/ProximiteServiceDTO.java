package fr.ulp.homeproximity.dto.request;

import lombok.Data;

@Data
public class ProximiteServiceDTO {
    private String typeService;
    private Double distance;
    private String nomService;


    public String getTypeService() {
        return typeService;
    }

    public ProximiteServiceDTO setTypeService(String typeService) {
        this.typeService = typeService;
        return this;
    }

    public Double getDistance() {
        return distance;
    }

    public ProximiteServiceDTO setDistance(Double distance) {
        this.distance = distance;
        return this;
    }

    public String getNomService() {
        return nomService;
    }

    public ProximiteServiceDTO setNomService(String nomService) {
        this.nomService = nomService;
        return this;
    }
}
