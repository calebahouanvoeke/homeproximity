package fr.ulp.homeproximity.repository;

import fr.ulp.homeproximity.entity.PhotoLogement;
import fr.ulp.homeproximity.enums.TypePhoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhotoLogementRepository extends JpaRepository<PhotoLogement, Long> {

    List<PhotoLogement> findByLogementIdOrderByOrdreAsc(Long logementId);

    List<PhotoLogement> findByLogementIdAndType(Long logementId, TypePhoto type);

    void deleteByLogementId(Long logementId);
}