package fr.ulp.homeproximity.repository;

import fr.ulp.homeproximity.entity.Utilisateur;
import fr.ulp.homeproximity.enums.TypeUtilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    Optional<Utilisateur> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Utilisateur> findByType(TypeUtilisateur type);

    List<Utilisateur> findByActifTrue();
}