package fr.ulp.homeproximity.service;

import fr.ulp.homeproximity.entity.Message;
import fr.ulp.homeproximity.entity.Utilisateur;
import fr.ulp.homeproximity.entity.Logement;
import fr.ulp.homeproximity.exception.ResourceNotFoundException;
import fr.ulp.homeproximity.repository.MessageRepository;
import fr.ulp.homeproximity.repository.UtilisateurRepository;
import fr.ulp.homeproximity.repository.LogementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final LogementRepository logementRepository;

    public MessageService(MessageRepository messageRepository, UtilisateurRepository utilisateurRepository, LogementRepository logementRepository) {
        this.messageRepository = messageRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.logementRepository = logementRepository;
    }

    @Transactional
    public Message envoyerMessage(Long expediteurId, Long destinataireId, Long logementId, String contenu) {
        Utilisateur expediteur = utilisateurRepository.findById(expediteurId)
                .orElseThrow(() -> new ResourceNotFoundException("Expéditeur introuvable"));

        Utilisateur destinataire = utilisateurRepository.findById(destinataireId)
                .orElseThrow(() -> new ResourceNotFoundException("Destinataire introuvable"));

        Logement logement = logementRepository.findById(logementId)
                .orElseThrow(() -> new ResourceNotFoundException("Logement introuvable"));

        Message message = new Message();
        message.setExpediteur(expediteur);
        message.setDestinataire(destinataire);
        message.setLogement(logement);
        message.setContenu(contenu);
        message.setLu(false);

        return messageRepository.save(message);
    }

    public List<Message> getConversation(Long user1Id, Long user2Id, Long logementId) {
        return messageRepository.findConversation(user1Id, user2Id, logementId);
    }

    @Transactional
    public void marquerCommeLu(Long messageId) {
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new ResourceNotFoundException("Message introuvable"));
        message.setLu(true);
        messageRepository.save(message);
    }

    public List<Message> getMessagesNonLus(Long utilisateurId) {
        return messageRepository.findByDestinataireIdAndLuFalseOrderByDateEnvoiDesc(utilisateurId);
    }
}