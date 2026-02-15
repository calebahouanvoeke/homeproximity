// RechercheResultatDTO.java
package fr.ulp.homeproximity.dto.response;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class RechercheResultatDTO {
    private Integer total;
    private Map<String, Long> parRegion;
    private List<LogementDTO> logements;


    public Integer getTotal() {
        return total;
    }

    public RechercheResultatDTO setTotal(Integer total) {
        this.total = total;
        return this;
    }

    public Map<String, Long> getParRegion() {
        return parRegion;
    }

    public RechercheResultatDTO setParRegion(Map<String, Long> parRegion) {
        this.parRegion = parRegion;
        return this;
    }

    public List<LogementDTO> getLogements() {
        return logements;
    }

    public RechercheResultatDTO setLogements(List<LogementDTO> logements) {
        this.logements = logements;
        return this;
    }
}