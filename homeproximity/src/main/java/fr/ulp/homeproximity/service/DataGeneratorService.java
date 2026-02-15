package fr.ulp.homeproximity.service;

import com.github.javafaker.Faker;
import fr.ulp.homeproximity.entity.*;
import fr.ulp.homeproximity.enums.*;
import fr.ulp.homeproximity.repository.*;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class DataGeneratorService {

    private final UtilisateurRepository utilisateurRepository;
    private final LogementRepository logementRepository;
    private final ProximiteServiceRepository proximiteServiceRepository;
    private final PhotoLogementRepository photoLogementRepository;
    private final PasswordEncoder passwordEncoder;
    private final GeometryFactory geometryFactory = new GeometryFactory();
    private final Faker faker = new Faker(new Locale("fr"));




    // Coordonnées des principales régions françaises
    private final Map<String, double[]> coordonneesRegions = Map.of(
            "Île-de-France", new double[]{48.8566, 2.3522},
            "Auvergne-Rhône-Alpes", new double[]{45.7640, 4.8357},
            "Nouvelle-Aquitaine", new double[]{44.8378, -0.5792},
            "Occitanie", new double[]{43.6047, 1.4442},
            "Provence-Alpes-Côte d'Azur", new double[]{43.2965, 5.3698},
            "Bretagne", new double[]{48.1173, -1.6778},
            "Grand Est", new double[]{48.5734, 7.7521},
            "Hauts-de-France", new double[]{50.6292, 3.0573}
    );

    public DataGeneratorService(UtilisateurRepository utilisateurRepository, LogementRepository logementRepository, ProximiteServiceRepository proximiteServiceRepository, PhotoLogementRepository photoLogementRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.logementRepository = logementRepository;
        this.proximiteServiceRepository = proximiteServiceRepository;
        this.photoLogementRepository = photoLogementRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void genererDonneesTest() {
        System.out.println("🚀 Génération des données de test...");

        // 1. Créer des utilisateurs
        List<Utilisateur> vendeurs = creerVendeurs(10);
        List<Utilisateur> acheteurs = creerAcheteurs(5);

        System.out.println("✅ " + vendeurs.size() + " vendeurs créés");
        System.out.println("✅ " + acheteurs.size() + " acheteurs créés");

        // 2. Créer des logements
        List<Logement> logements = creerLogements(vendeurs, 50);
        System.out.println("✅ " + logements.size() + " logements créés");

        // 3. Ajouter des services de proximité
        ajouterServicesProximite(logements);
        System.out.println("✅ Services de proximité ajoutés");

        // 4. Ajouter des photos
        ajouterPhotos(logements);
        System.out.println("✅ Photos ajoutées");

        System.out.println("🎉 Génération terminée avec succès !");
    }

    private List<Utilisateur> creerVendeurs(int nombre) {
        List<Utilisateur> vendeurs = new ArrayList<>();

        for (int i = 0; i < nombre; i++) {
            Utilisateur vendeur = new Utilisateur();
            vendeur.setPrenom(faker.name().firstName());
            vendeur.setNom(faker.name().lastName());
            vendeur.setEmail("vendeur" + i + "@homeproximity.fr");
            vendeur.setTelephone(faker.phoneNumber().cellPhone());
            vendeur.setMotDePasse(passwordEncoder.encode("password123"));
            vendeur.setType(i % 3 == 0 ? TypeUtilisateur.AGENCE : TypeUtilisateur.VENDEUR);
            vendeur.setActif(true);

            vendeurs.add(utilisateurRepository.save(vendeur));
        }

        return vendeurs;
    }

    private List<Utilisateur> creerAcheteurs(int nombre) {
        List<Utilisateur> acheteurs = new ArrayList<>();

        for (int i = 0; i < nombre; i++) {
            Utilisateur acheteur = new Utilisateur();
            acheteur.setPrenom(faker.name().firstName());
            acheteur.setNom(faker.name().lastName());
            acheteur.setEmail("acheteur" + i + "@homeproximity.fr");
            acheteur.setTelephone(faker.phoneNumber().cellPhone());
            acheteur.setMotDePasse(passwordEncoder.encode("password123"));
            acheteur.setType(TypeUtilisateur.ACHETEUR);
            acheteur.setActif(true);

            acheteurs.add(utilisateurRepository.save(acheteur));
        }

        return acheteurs;
    }

    private List<Logement> creerLogements(List<Utilisateur> vendeurs, int nombre) {
        List<Logement> logements = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < nombre; i++) {
            Logement logement = new Logement();

            // Type de bien
            TypeBien typeBien = TypeBien.values()[random.nextInt(TypeBien.values().length)];
            logement.setTypeBien(typeBien);

            // Nombre de pièces selon le type
            if (typeBien == TypeBien.STUDIO) {
                logement.setNbPieces(1);
            } else {
                logement.setNbPieces(random.nextInt(4) + 2); // T2 à T5
            }

            // Titre
            logement.setTitre(typeBien.getLibelle() + " T" + logement.getNbPieces() +
                    " - " + (100 + random.nextInt(150)) + "m²");

            // Prix selon superficie
            double surface = 50 + random.nextInt(150);
            logement.setSurface(surface);
            logement.setPrix(surface * (3000 + random.nextInt(5000)));

            // Zone
            logement.setZone(TypeZone.values()[random.nextInt(TypeZone.values().length)]);

            // Région aléatoire
            List<String> regions = new ArrayList<>(coordonneesRegions.keySet());
            String region = regions.get(random.nextInt(regions.size()));
            logement.setRegion(region);

            // Ville
            logement.setVille(faker.address().city());
            logement.setAdresse(faker.address().streetAddress());
            logement.setCodePostal(String.valueOf(10000 + random.nextInt(90000)));

            // Coordonnées avec variation aléatoire
            double[] baseCoords = coordonneesRegions.get(region);
            double lat = baseCoords[0] + (random.nextDouble() - 0.5) * 0.5;
            double lon = baseCoords[1] + (random.nextDouble() - 0.5) * 0.5;

            Point point = geometryFactory.createPoint(new Coordinate(lon, lat));
            point.setSRID(4326);
            logement.setCoordonnees(point);

            // Extérieur
            if (random.nextBoolean()) {
                logement.setExterieur(
                        TypeExterieur.values()[random.nextInt(TypeExterieur.values().length - 1)]
                );
            }

            // Niveau de bruit
            logement.setNiveauBruit(40 + random.nextInt(40)); // 40-80 dB

            // Description
            logement.setDescription(
                    "Magnifique " + typeBien.getLibelle().toLowerCase() +
                            " de " + logement.getNbPieces() + " pièces, idéalement situé. " +
                            "Proche de toutes commodités."
            );

            // Vendeur
            logement.setVendeur(vendeurs.get(random.nextInt(vendeurs.size())));
            logement.setActif(true);

            logements.add(logementRepository.save(logement));
        }

        return logements;
    }

    private void ajouterServicesProximite(List<Logement> logements) {
        Random random = new Random();

        for (Logement logement : logements) {
            // Ajouter 2 à 5 services aléatoires
            int nbServices = 2 + random.nextInt(4);
            List<TypeService> servicesDisponibles = new ArrayList<>(Arrays.asList(TypeService.values()));
            Collections.shuffle(servicesDisponibles);

            for (int i = 0; i < nbServices && i < servicesDisponibles.size(); i++) {
                ProximiteService prox = new ProximiteService();
                prox.setLogement(logement);
                prox.setTypeService(servicesDisponibles.get(i));
                prox.setDistance(500.0 + random.nextDouble() * 4500); // 500m à 5km
                prox.setNomService(genererNomService(servicesDisponibles.get(i)));

                proximiteServiceRepository.save(prox);
            }
        }
    }

    private String genererNomService(TypeService type) {
        return switch (type) {
            case ECOLE -> "École " + faker.name().lastName();
            case COMMERCE -> "Supermarché " + faker.company().name();
            case SANTE -> "Centre médical " + faker.address().cityName();
            case TRANSPORT -> "Gare " + faker.address().cityName();
            case METRO -> "Station " + faker.address().streetName();
        };
    }

    private void ajouterPhotos(List<Logement> logements) {
        Random random = new Random();
        String[] photosExemples = {
                "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2",
                "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688",
                "https://images.unsplash.com/photo-1484154218962-a197022b5858"
        };

        for (Logement logement : logements) {
            // Ajouter 2 à 4 photos par logement
            int nbPhotos = 2 + random.nextInt(3);

            for (int i = 0; i < nbPhotos; i++) {
                PhotoLogement photo = new PhotoLogement();
                photo.setLogement(logement);
                photo.setType(TypePhoto.values()[random.nextInt(TypePhoto.values().length)]);
                photo.setUrl(photosExemples[random.nextInt(photosExemples.length)]);
                photo.setOrdre(i + 1);
                photo.setDescription("Photo " + (i + 1));

                photoLogementRepository.save(photo);
            }
        }
    }
}