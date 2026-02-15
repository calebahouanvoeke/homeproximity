package fr.ulp.homeproximity.repository;

import fr.ulp.homeproximity.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    // Messages entre deux utilisateurs pour un logement
    @Query("SELECT m FROM Message m WHERE " +
            "((m.expediteur.id = :user1Id AND m.destinataire.id = :user2Id) OR " +
            " (m.expediteur.id = :user2Id AND m.destinataire.id = :user1Id)) " +
            "AND m.logement.id = :logementId " +
            "ORDER BY m.dateEnvoi ASC")
    List<Message> findConversation(
            @Param("user1Id") Long user1Id,
            @Param("user2Id") Long user2Id,
            @Param("logementId") Long logementId
    );

    // Messages reçus non lus
    List<Message> findByDestinataireIdAndLuFalseOrderByDateEnvoiDesc(Long destinataireId);

    // Toutes les conversations d'un utilisateur
    @Query("SELECT DISTINCT m FROM Message m WHERE " +
            "m.expediteur.id = :userId OR m.destinataire.id = :userId " +
            "ORDER BY m.dateEnvoi DESC")
    List<Message> findConversationsUtilisateur(@Param("userId") Long userId);
}