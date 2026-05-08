package com.isep.gestion_pharmacie.repository;

import com.isep.gestion_pharmacie.model.Pharmacie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PharmacieRepository extends JpaRepository<Pharmacie, Long> {

    // Rechercher par localité
    List<Pharmacie> findByLocalite(String localite);

    // Rechercher par nom
    List<Pharmacie> findByNomContaining(String nom);
}
