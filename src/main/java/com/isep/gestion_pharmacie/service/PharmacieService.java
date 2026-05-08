package com.isep.gestion_pharmacie.service;


import com.isep.gestion_pharmacie.model.Pharmacie;
import com.isep.gestion_pharmacie.repository.PharmacieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PharmacieService {

    private static final Logger logger = LoggerFactory.getLogger(PharmacieService.class);

    @Autowired
    private PharmacieRepository repository;

    public List<Pharmacie> getToutesLesPharmacies() {
        logger.info("Récupération de toutes les pharmacies");
        return repository.findAll();
    }

    public Optional<Pharmacie> getPharmacieParId(Long id) {
        logger.debug("Recherche pharmacie avec id : {}", id);
        return repository.findById(id);
    }

    public List<Pharmacie> getPharmaciesParLocalite(String localite) {
        logger.debug("Recherche pharmacies à : {}", localite);
        return repository.findByLocalite(localite);
    }

    public Pharmacie ajouterPharmacie(Pharmacie pharmacie) {
        logger.info("Ajout pharmacie : {}", pharmacie.getNom());
        return repository.save(pharmacie);
    }

    public Optional<Pharmacie> modifierPharmacie(Long id, Pharmacie pharmacieModifiee) {
        return repository.findById(id).map(pharmacie -> {
            pharmacie.setNom(pharmacieModifiee.getNom());
            pharmacie.setLocalite(pharmacieModifiee.getLocalite());
            pharmacie.setAdresse(pharmacieModifiee.getAdresse());
            pharmacie.setTel(pharmacieModifiee.getTel());
            pharmacie.setEmail(pharmacieModifiee.getEmail());
            logger.info("Modification pharmacie id : {}", id);
            return repository.save(pharmacie);
        });
    }

    public void supprimerPharmacie(Long id) {
        logger.info("Suppression pharmacie id : {}", id);
        repository.deleteById(id);
    }
}
