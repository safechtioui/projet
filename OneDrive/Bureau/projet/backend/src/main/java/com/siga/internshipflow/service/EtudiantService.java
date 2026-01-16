package com.siga.internshipflow.service;

import com.siga.internshipflow.dto.EtudiantRequest;
import com.siga.internshipflow.model.Etudiant;
import com.siga.internshipflow.repository.EtudiantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;

    public EtudiantService(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    public Etudiant create(EtudiantRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Requête étudiant invalide");
        }
        Objects.requireNonNull(request.email(), "Email manquant");
        Objects.requireNonNull(request.nom(), "Nom manquant");
        Objects.requireNonNull(request.prenom(), "Prénom manquant");
        Objects.requireNonNull(request.telephone(), "Téléphone manquant");
        Objects.requireNonNull(request.ecole(), "Ecole manquante");
        Objects.requireNonNull(request.niveau(), "Niveau manquant");
        etudiantRepository.findByEmail(request.email()).ifPresent(existing -> {
            throw new IllegalArgumentException("Etudiant déjà enregistré avec cet email");
        });

        Etudiant etudiant = new Etudiant();
        etudiant.setNom(request.nom());
        etudiant.setPrenom(request.prenom());
        etudiant.setEmail(request.email());
        etudiant.setTelephone(request.telephone());
        etudiant.setEcole(request.ecole());
        etudiant.setNiveau(request.niveau());
        etudiant.setMoyenne(request.moyenne());
        etudiant.setCompetences(request.competences());
        return etudiantRepository.save(etudiant);
    }

    @Transactional(readOnly = true)
    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Etudiant findById(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Etudiant introuvable"));
    }
}
