package fr.ulp.homeproximity.repository;

import fr.ulp.homeproximity.entity.ProximiteService;
import fr.ulp.homeproximity.enums.TypeService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProximiteServiceRepository extends JpaRepository<ProximiteService, Long> {

    List<ProximiteService> findByLogementId(Long logementId);

    List<ProximiteService> findByLogementIdAndTypeService(Long logementId, TypeService typeService);

    void deleteByLogementId(Long logementId);
}