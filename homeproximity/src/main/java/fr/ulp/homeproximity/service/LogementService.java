package fr.ulp.homeproximity.service;

import fr.ulp.homeproximity.dto.request.CriteresRechercheDTO;
import fr.ulp.homeproximity.dto.request.LogementCreateDTO;
import fr.ulp.homeproximity.dto.response.LogementDTO;
import fr.ulp.homeproximity.dto.response.ProximiteDTO;
import fr.ulp.homeproximity.dto.response.RechercheResultatDTO;
import fr.ulp.homeproximity.dto.response.VendeurSimpleDTO;
import fr.ulp.homeproximity.entity.*;
import fr.ulp.homeproximity.enums.*;
import fr.ulp.homeproximity.exception.BusinessException;
import fr.ulp.homeproximity.exception.ResourceNotFoundException;
import fr.ulp.homeproximity.repository.*;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class LogementService {

    private final LogementRepository logementRepository;
    private final ProximiteServiceRepository proximiteServiceRepository;
    private final FavoriRepository favoriRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final GeometryFactory geometryFactory = new GeometryFactory();

    public LogementService(LogementRepository logementRepository, ProximiteServiceRepository proximiteServiceRepository, FavoriRepository favoriRepository, UtilisateurRepository utilisateurRepository) {
        this.logementRepository = logementRepository;
        this.proximiteServiceRepository = proximiteServiceRepository;
        this.favoriRepository = favoriRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    /**
     * Recherche principale avec tous les critères
     */
    public RechercheResultatDTO rechercherLogements(CriteresRechercheDTO criteres, Long acheteurId) {
        List<Logement> logements;

        // Cas 1: Recherche avec services à proximité
        if (criteres.getServicesProximite() != null && !criteres.getServicesProximite().isEmpty()) {
            logements = rechercherAvecProximite(criteres);
        }
        // Cas 2: Recherche avec nombre de pièces spécifique
        else if (criteres.getNbPieces() != null && !criteres.getNbPieces().isEmpty()) {
            logements = rechercherAvecPieces(criteres);
        }
        // Cas 3: Recherche de base
        else {
            logements = rechercherBase(criteres);
        }

        // Filtrer par extérieur si spécifié
        if (criteres.getExterieur() != null && !criteres.getExterieur().isEmpty()) {
            logements = filtrerParExterieur(logements, criteres.getExterieur());
        }

        // Convertir en DTO
        List<LogementDTO> logementsDTO = logements.stream()
                .map(l -> convertirEnDTO(l, acheteurId))
                .collect(Collectors.toList());

        // Grouper par région
        Map<String, Long> parRegion = logementsDTO.stream()
                .collect(Collectors.groupingBy(
                        LogementDTO::getRegion,
                        Collectors.counting()
                ));

        // Trier les logements par pertinence (match 100% en premier)
        logementsDTO = trierParPertinence(logementsDTO, criteres);

        RechercheResultatDTO resultat = new RechercheResultatDTO();
        resultat.setTotal(logementsDTO.size());
        resultat.setParRegion(parRegion);
        resultat.setLogements(logementsDTO);

        return resultat;
    }

    private List<Logement> rechercherBase(CriteresRechercheDTO criteres) {
        TypeZone zone = criteres.getZone() != null ? TypeZone.valueOf(criteres.getZone()) : null;
        TypeBien typeBien = criteres.getTypeBien() != null ? TypeBien.valueOf(criteres.getTypeBien()) : null;

        return logementRepository.rechercherParCriteresBase(
                criteres.getBudgetMax(),
                zone,
                typeBien
        );
    }

    private List<Logement> rechercherAvecPieces(CriteresRechercheDTO criteres) {
        TypeZone zone = criteres.getZone() != null ? TypeZone.valueOf(criteres.getZone()) : null;
        TypeBien typeBien = TypeBien.valueOf(criteres.getTypeBien());

        return logementRepository.rechercherAvecPieces(
                criteres.getBudgetMax(),
                zone,
                typeBien,
                criteres.getNbPieces()
        );
    }

    private List<Logement> rechercherAvecProximite(CriteresRechercheDTO criteres) {
        return logementRepository.rechercherAvecServices(
                criteres.getBudgetMax(),
                criteres.getZone(),
                criteres.getTypeBien(),
                criteres.getServicesProximite(),
                criteres.getRayon(),
                (long) criteres.getServicesProximite().size()
        );
    }

    private List<Logement> filtrerParExterieur(List<Logement> logements, List<String> exterieursRecherches) {
        return logements.stream()
                .filter(l -> l.getExterieur() != null &&
                        exterieursRecherches.contains(l.getExterieur().name()))
                .collect(Collectors.toList());
    }

    /**
     * Trier par pertinence : 100% match en premier
     */
    private List<LogementDTO> trierParPertinence(List<LogementDTO> logements, CriteresRechercheDTO criteres) {
        return logements.stream()
                .sorted((l1, l2) -> {
                    int score1 = calculerScorePertinence(l1, criteres);
                    int score2 = calculerScorePertinence(l2, criteres);
                    return Integer.compare(score2, score1); // Ordre décroissant
                })
                .collect(Collectors.toList());
    }

    private int calculerScorePertinence(LogementDTO logement, CriteresRechercheDTO criteres) {
        int score = 0;

        // Budget respecté
        if (logement.getPrix() <= criteres.getBudgetMax()) score += 30;

        // Zone correcte
        if (criteres.getZone() != null && criteres.getZone().equals(logement.getZone())) {
            score += 20;
        }

        // Type de bien correct
        if (criteres.getTypeBien() != null && criteres.getTypeBien().equals(logement.getTypeBien())) {
            score += 20;
        }

        // Nombre de pièces
        if (criteres.getNbPieces() != null && criteres.getNbPieces().contains(logement.getNbPieces())) {
            score += 15;
        }

        // Extérieur
        if (criteres.getExterieur() != null &&
                logement.getExterieur() != null &&
                criteres.getExterieur().contains(logement.getExterieur())) {
            score += 15;
        }

        return score;
    }

    /**
     * Obtenir les logements d'une région
     */
    public List<LogementDTO> getLogementsParRegion(String region, Long acheteurId) {
        List<Logement> logements = logementRepository.findByRegionAndActifTrue(region);
        return logements.stream()
                .map(l -> convertirEnDTO(l, acheteurId))
                .collect(Collectors.toList());
    }

    /**
     * Obtenir le détail d'un logement
     */
    public LogementDTO getLogementById(Long id, Long acheteurId) {
        Logement logement = logementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Logement introuvable"));
        return convertirEnDTO(logement, acheteurId);
    }

    /**
     * Créer un nouveau logement (Vendeur)
     */
    @Transactional
    public LogementDTO creerLogement(LogementCreateDTO dto, Long vendeurId) {
        Utilisateur vendeur = utilisateurRepository.findById(vendeurId)
                .orElseThrow(() -> new ResourceNotFoundException("Vendeur introuvable"));

        if (vendeur.getType() != TypeUtilisateur.VENDEUR &&
                vendeur.getType() != TypeUtilisateur.AGENCE) {
            throw new BusinessException("Seuls les vendeurs et agences peuvent créer des annonces");
        }

        Logement logement = new Logement();
        logement.setTitre(dto.getTitre());
        logement.setPrix(dto.getPrix());
        logement.setSurface(dto.getSurface());
        logement.setNbPieces(dto.getNbPieces());
        logement.setZone(TypeZone.valueOf(dto.getZone()));
        logement.setTypeBien(TypeBien.valueOf(dto.getTypeBien()));
        logement.setRegion(dto.getRegion());
        logement.setVille(dto.getVille());
        logement.setAdresse(dto.getAdresse());
        logement.setCodePostal(dto.getCodePostal());

        // Créer le point géographique (PostGIS)
        Point point = geometryFactory.createPoint(
                new Coordinate(dto.getLongitude(), dto.getLatitude())
        );
        point.setSRID(4326); // WGS84
        logement.setCoordonnees(point);

        if (dto.getExterieur() != null) {
            logement.setExterieur(TypeExterieur.valueOf(dto.getExterieur()));
        }
        logement.setNiveauBruit(dto.getNiveauBruit());
        logement.setDescription(dto.getDescription());
        logement.setVendeur(vendeur);
        logement.setActif(true);

        Logement saved = logementRepository.save(logement);

        // Créer les services à proximité
        if (dto.getProximites() != null) {
            for (var proxDTO : dto.getProximites()) {
                ProximiteService prox = new ProximiteService();
                prox.setLogement(saved);
                prox.setTypeService(TypeService.valueOf(proxDTO.getTypeService()));
                prox.setDistance(proxDTO.getDistance());
                prox.setNomService(proxDTO.getNomService());
                proximiteServiceRepository.save(prox);
            }
        }

        return convertirEnDTO(saved, null);
    }

    /**
     * Modifier un logement
     */
    @Transactional
    public LogementDTO modifierLogement(Long id, LogementCreateDTO dto, Long vendeurId) {
        Logement logement = logementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Logement introuvable"));

        if (!logement.getVendeur().getId().equals(vendeurId)) {
            throw new BusinessException("Vous n'êtes pas autorisé à modifier ce logement");
        }

        // Mettre à jour les champs
        logement.setTitre(dto.getTitre());
        logement.setPrix(dto.getPrix());
        logement.setSurface(dto.getSurface());
        logement.setDescription(dto.getDescription());
        // ... autres champs

        Logement updated = logementRepository.save(logement);
        return convertirEnDTO(updated, null);
    }

    /**
     * Supprimer un logement
     */
    @Transactional
    public void supprimerLogement(Long id, Long vendeurId) {
        Logement logement = logementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Logement introuvable"));

        if (!logement.getVendeur().getId().equals(vendeurId)) {
            throw new BusinessException("Vous n'êtes pas autorisé à supprimer ce logement");
        }

        logement.setActif(false); // Soft delete
        logementRepository.save(logement);
    }

    /**
     * Conversion en DTO
     */
    LogementDTO convertirEnDTO(Logement logement, Long acheteurId) {
        LogementDTO dto = new LogementDTO();
        dto.setId(logement.getId());
        dto.setTitre(logement.getTitre());
        dto.setPrix(logement.getPrix());
        dto.setSurface(logement.getSurface());
        dto.setNbPieces(logement.getNbPieces());
        dto.setZone(logement.getZone().name());
        dto.setTypeBien(logement.getTypeBien().name());
        dto.setRegion(logement.getRegion());
        dto.setVille(logement.getVille());
        dto.setAdresse(logement.getAdresse());

        if (logement.getCoordonnees() != null) {
            dto.setLongitude(logement.getCoordonnees().getX());
            dto.setLatitude(logement.getCoordonnees().getY());
        }

        if (logement.getExterieur() != null) {
            dto.setExterieur(logement.getExterieur().name());
        }
        dto.setNiveauBruit(logement.getNiveauBruit());
        dto.setDescription(logement.getDescription());
        dto.setDateCreation(logement.getDateCreation());

        // Vendeur
        VendeurSimpleDTO vendeur = new VendeurSimpleDTO();
        vendeur.setId(logement.getVendeur().getId());
        vendeur.setPrenom(logement.getVendeur().getPrenom());
        vendeur.setNom(logement.getVendeur().getNom());
        vendeur.setEmail(logement.getVendeur().getEmail());
        vendeur.setTelephone(logement.getVendeur().getTelephone());
        vendeur.setType(logement.getVendeur().getType().name());
        dto.setVendeur(vendeur);

        // Photos
        if (logement.getPhotos() != null) {
            dto.setPhotosUrls(
                    logement.getPhotos().stream()
                            .map(PhotoLogement::getUrl)
                            .collect(Collectors.toList())
            );
        }

        // Proximités
        if (logement.getProximites() != null) {
            dto.setProximites(
                    logement.getProximites().stream()
                            .map(p -> {
                                ProximiteDTO pDto = new ProximiteDTO();
                                pDto.setTypeService(p.getTypeService().name());
                                pDto.setDistance(p.getDistance());
                                pDto.setNomService(p.getNomService());
                                return pDto;
                            })
                            .collect(Collectors.toList())
            );
        }

        // Vérifier si c'est un favori
        if (acheteurId != null) {
            dto.setEstFavori(
                    favoriRepository.existsByAcheteurIdAndLogementId(acheteurId, logement.getId())
            );
        }

        return dto;
    }
}