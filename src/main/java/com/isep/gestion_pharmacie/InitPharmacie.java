package com.isep.gestion_pharmacie;


import com.isep.gestion_pharmacie.model.Pharmacie;
import com.isep.gestion_pharmacie.repository.PharmacieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile({"dev", "test"})  // S'exécute UNIQUEMENT si profil dev ou test
public class InitPharmacie implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(InitPharmacie.class);

    private final PharmacieRepository repository;

    public InitPharmacie(PharmacieRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        logger.info("=== Initialisation des données de test ===");

        Pharmacie p1 = new Pharmacie();
        p1.setNom("Pharmacie Centrale");
        p1.setLocalite("Dakar");
        p1.setAdresse("Avenue Cheikh Anta Diop");
        p1.setTel("338201234");
        p1.setEmail("centrale@pharmacie.sn");

        Pharmacie p2 = new Pharmacie();
        p2.setNom("Pharmacie Diamniadio");
        p2.setLocalite("Diamniadio");
        p2.setAdresse("Zone industrielle");
        p2.setTel("338205678");
        // Pas d'email — c'est optionnel

        repository.save(p1);
        repository.save(p2);

        logger.info("=== {} pharmacies initialisées ===", repository.count());
    }
}