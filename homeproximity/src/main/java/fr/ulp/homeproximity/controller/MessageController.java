package fr.ulp.homeproximity.controller;

import fr.ulp.homeproximity.entity.Message;
import fr.ulp.homeproximity.service.MessageService;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "http://localhost:4200")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping("/envoyer")
    public ResponseEntity<Message> envoyer(
            @RequestBody EnvoyerMessageRequest request,
            @RequestHeader("X-User-Id") Long expediteurId
    ) {
        Message message = messageService.envoyerMessage(
                expediteurId,
                request.getDestinataireId(),
                request.getLogementId(),
                request.getContenu()
        );
        return ResponseEntity.ok(message);
    }

    @GetMapping("/conversation")
    public ResponseEntity<List<Message>> getConversation(
            @RequestParam Long autreUserId,
            @RequestParam Long logementId,
            @RequestHeader("X-User-Id") Long userId
    ) {
        return ResponseEntity.ok(
                messageService.getConversation(userId, autreUserId, logementId)
        );
    }

    @GetMapping("/non-lus")
    public ResponseEntity<List<Message>> getNonLus(
            @RequestHeader("X-User-Id") Long userId
    ) {
        return ResponseEntity.ok(messageService.getMessagesNonLus(userId));
    }

    @PutMapping("/{id}/marquer-lu")
    public ResponseEntity<Void> marquerLu(@PathVariable Long id) {
        messageService.marquerCommeLu(id);
        return ResponseEntity.ok().build();
    }
}

@Data
class EnvoyerMessageRequest {
    private Long destinataireId;
    private Long logementId;
    private String contenu;


    public Long getDestinataireId() {
        return destinataireId;
    }

    public EnvoyerMessageRequest setDestinataireId(Long destinataireId) {
        this.destinataireId = destinataireId;
        return this;
    }

    public Long getLogementId() {
        return logementId;
    }

    public EnvoyerMessageRequest setLogementId(Long logementId) {
        this.logementId = logementId;
        return this;
    }

    public String getContenu() {
        return contenu;
    }

    public EnvoyerMessageRequest setContenu(String contenu) {
        this.contenu = contenu;
        return this;
    }
}