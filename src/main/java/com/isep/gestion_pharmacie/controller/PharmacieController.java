package com.isep.gestion_pharmacie.controller;

import com.isep.gestion_pharmacie.model.Pharmacie;
import com.isep.gestion_pharmacie.service.PharmacieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/pharmacies")
public class PharmacieController {

    @Autowired
    private PharmacieService service;

    // GET toutes les pharmacies
    @GetMapping
    public List<Pharmacie> getAll() {
        return service.getToutesLesPharmacies();
    }

    // GET une pharmacie par id
    @GetMapping("/{id}")
    public ResponseEntity<Pharmacie> getById(@PathVariable Long id) {
        return service.getPharmacieParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET par localité
    @GetMapping("/localite/{localite}")
    public List<Pharmacie> getByLocalite(@PathVariable String localite) {
        return service.getPharmaciesParLocalite(localite);
    }

    // POST ajouter une pharmacie
    @PostMapping
    public ResponseEntity<Pharmacie> ajouter(@Valid @RequestBody Pharmacie pharmacie) {
        Pharmacie sauvegardee = service.ajouterPharmacie(pharmacie);
        return ResponseEntity.status(HttpStatus.CREATED).body(sauvegardee);
    }

    // PUT modifier une pharmacie
    @PutMapping("/{id}")
    public ResponseEntity<Pharmacie> modifier(@PathVariable Long id,
                                              @Valid @RequestBody Pharmacie pharmacie) {
        return service.modifierPharmacie(id, pharmacie)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE supprimer une pharmacie
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        service.supprimerPharmacie(id);
        return ResponseEntity.noContent().build();
    }
}