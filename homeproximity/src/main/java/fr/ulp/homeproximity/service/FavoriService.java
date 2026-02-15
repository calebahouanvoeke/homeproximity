package fr.ulp.homeproximity.service;

import fr.ulp.homeproximity.dto.response.LogementDTO;
import fr.ulp.homeproximity.entity.Favori;
import fr.ulp.homeproximity.entity.Logement;
import fr.ulp.homeproximity.entity.Utilisateur;
import fr.ulp.homeproximity.exception.BusinessException;
import fr.ulp.homeproximity.exception.ResourceNotFoundException;
import fr.ulp.homeproximity.repository.FavoriRepository;
import fr.ulp.homeproximity.repository.LogementRepository;
import fr.ulp.homeproximity.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FavoriService {

    private final FavoriRepository favoriRepository;
    private final LogementRepository logementRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final LogementService logementService;

    public FavoriService(FavoriRepository favoriRepository, LogementRepository logementRepository, UtilisateurRepository utilisateurRepository, LogementService logementService) {
        this.favoriRepository = favoriRepository;
        this.logementRepository = logementRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.logementService = logementService;
    }

    /**
     * Ajouter un logement aux favoris
     */
    @Transactional
    public void ajouterFavori(Long acheteurId, Long logementId) {
        // Vérifier si déjà en favori
        if (favoriRepository.existsByAcheteurIdAndLogementId(acheteurId, logementId)) {
            throw new BusinessException("Ce logement est déjà dans vos favoris");
        }

        Utilisateur acheteur = utilisateurRepository.findById(acheteurId)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));

        Logement logement = logementRepository.findById(logementId)
                .orElseThrow(() -> new ResourceNotFoundException("Logement introuvable"));

        Favori favori = new Favori();
        favori.setAcheteur(acheteur);
        favori.setLogement(logement);

        favoriRepository.save(favori);
    }

    /**
     * Retirer un logement des favoris
     */
    @Transactional
    public void retirerFavori(Long acheteurId, Long logementId) {
        favoriRepository.deleteByAcheteurIdAndLogementId(acheteurId, logementId);
    }

    /**
     * Obtenir tous les favoris d'un acheteur
     */
    public List<LogementDTO> getFavoris(Long acheteurId) {
        List<Favori> favoris = favoriRepository.findFavorisAvecDetailsParAcheteur(acheteurId);

        return favoris.stream()
                .map(f -> logementService.convertirEnDTO(f.getLogement(), acheteurId))
                .collect(Collectors.toList());
    }
}