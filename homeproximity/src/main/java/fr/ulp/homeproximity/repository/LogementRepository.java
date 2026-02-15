package fr.ulp.homeproximity.repository;

import fr.ulp.homeproximity.entity.Logement;
import fr.ulp.homeproximity.enums.TypeBien;
import fr.ulp.homeproximity.enums.TypeZone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LogementRepository extends JpaRepository<Logement, Long> {

    // Recherche simple par région
    List<Logement> findByRegionAndActifTrue(String region);

    // Recherche par critères de base
    @Query("SELECT l FROM Logement l WHERE l.actif = true " +
            "AND (:prixMax IS NULL OR l.prix <= :prixMax) " +
            "AND (:zone IS NULL OR l.zone = :zone) " +
            "AND (:typeBien IS NULL OR l.typeBien = :typeBien)")
    List<Logement> rechercherParCriteresBase(
            @Param("prixMax") Double prixMax,
            @Param("zone") TypeZone zone,
            @Param("typeBien") TypeBien typeBien
    );

    // Recherche avec nombre de pièces
    @Query("SELECT DISTINCT l FROM Logement l WHERE l.actif = true " +
            "AND l.prix <= :prixMax " +
            "AND (:zone IS NULL OR l.zone = :zone) " +
            "AND l.typeBien = :typeBien " +
            "AND l.nbPieces IN :nbPieces")
    List<Logement> rechercherAvecPieces(
            @Param("prixMax") Double prixMax,
            @Param("zone") TypeZone zone,
            @Param("typeBien") TypeBien typeBien,
            @Param("nbPieces") List<Integer> nbPieces
    );

    // Recherche géographique dans un rayon (PostGIS)
    @Query(value =
            "SELECT DISTINCT l.* FROM logements l " +
                    "INNER JOIN proximite_services ps ON l.id = ps.logement_id " +
                    "WHERE l.actif = true " +
                    "AND l.prix <= :prixMax " +
                    "AND (:zone IS NULL OR l.zone = CAST(:zone AS varchar)) " +
                    "AND (:typeBien IS NULL OR l.type_bien = CAST(:typeBien AS varchar)) " +
                    "AND ps.type_service IN :services " +
                    "AND ps.distance <= :rayon " +
                    "GROUP BY l.id " +
                    "HAVING COUNT(DISTINCT ps.type_service) = :nbServices",
            nativeQuery = true)
    List<Logement> rechercherAvecServices(
            @Param("prixMax") Double prixMax,
            @Param("zone") String zone,
            @Param("typeBien") String typeBien,
            @Param("services") List<String> services,
            @Param("rayon") Double rayon,
            @Param("nbServices") Long nbServices
    );

    // Trouver logements dans un rayon géographique d'un point
    @Query(value =
            "SELECT l.* FROM logements l " +
                    "WHERE l.actif = true " +
                    "AND ST_DWithin(" +
                    "   l.coordonnees::geography, " +
                    "   ST_SetSRID(ST_MakePoint(:longitude, :latitude), 4326)::geography, " +
                    "   :rayon" +
                    ") " +
                    "ORDER BY ST_Distance(l.coordonnees::geography, " +
                    "   ST_SetSRID(ST_MakePoint(:longitude, :latitude), 4326)::geography)",
            nativeQuery = true)
    List<Logement> trouverDansRayonGeographique(
            @Param("longitude") Double longitude,
            @Param("latitude") Double latitude,
            @Param("rayon") Double rayon
    );

    // Logements d'un vendeur
    List<Logement> findByVendeurIdAndActifTrue(Long vendeurId);

    // Compter par région
    @Query("SELECT l.region, COUNT(l) FROM Logement l " +
            "WHERE l.actif = true " +
            "GROUP BY l.region")
    List<Object[]> compterParRegion();
}