package fr.ulp.homeproximity.repository;

import fr.ulp.homeproximity.entity.Favori;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriRepository extends JpaRepository<Favori, Long> {

    List<Favori> findByAcheteurIdOrderByDateAjoutDesc(Long acheteurId);

    Optional<Favori> findByAcheteurIdAndLogementId(Long acheteurId, Long logementId);

    boolean existsByAcheteurIdAndLogementId(Long acheteurId, Long logementId);

    void deleteByAcheteurIdAndLogementId(Long acheteurId, Long logementId);

    @Query("SELECT f FROM Favori f " +
            "JOIN FETCH f.logement l " +
            "JOIN FETCH l.vendeur " +
            "WHERE f.acheteur.id = :acheteurId " +
            "ORDER BY f.dateAjout DESC")
    List<Favori> findFavorisAvecDetailsParAcheteur(@Param("acheteurId") Long acheteurId);
}