package com.siga.internshipflow.service;

import com.siga.internshipflow.dto.CandidatureRequest;
import com.siga.internshipflow.model.Candidature;
import com.siga.internshipflow.model.Candidature.StatutCandidature;
import com.siga.internshipflow.model.Etudiant;
import com.siga.internshipflow.repository.CandidatureRepository;
import com.siga.internshipflow.repository.EtudiantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CandidatureService {

    private final CandidatureRepository candidatureRepository;
    private final EtudiantRepository etudiantRepository;

    public CandidatureService(CandidatureRepository candidatureRepository, EtudiantRepository etudiantRepository) {
        this.candidatureRepository = candidatureRepository;
        this.etudiantRepository = etudiantRepository;
    }

    public Candidature create(CandidatureRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Requête candidature invalide");
        }
        if (request.etudiantId() == null) {
            throw new IllegalArgumentException("Identifiant étudiant manquant");
        }
        Etudiant etudiant = etudiantRepository.findById(request.etudiantId())
                .orElseThrow(() -> new IllegalArgumentException("Etudiant introuvable"));

        Candidature candidature = new Candidature();
        candidature.setEtudiant(etudiant);
        if (request.sujetPFE() == null) {
            throw new IllegalArgumentException("Sujet PFE manquant");
        }
        candidature.setSujetPFE(request.sujetPFE());
        if (request.description() == null) {
            throw new IllegalArgumentException("Description manquante");
        }
        candidature.setDescription(request.description());
        candidature.setStatut(StatutCandidature.DEPOSEE);
        candidature.setScore(null);
        return candidatureRepository.save(candidature);
    }

    @Transactional(readOnly = true)
    public List<Candidature> findAll() {
        return candidatureRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Candidature> findByStatut(StatutCandidature statut) {
        if (statut == null) {
            throw new IllegalArgumentException("Statut manquant");
        }
        return candidatureRepository.findByStatut(statut);
    }

    @Transactional(readOnly = true)
    public Candidature findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Identifiant candidature manquant");
        }
        return candidatureRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Candidature introuvable"));
    }

    public Candidature updateStatut(Long id, StatutCandidature statut, String commentaireRH) {
        if (id == null) {
            throw new IllegalArgumentException("Identifiant candidature manquant");
        }
        if (statut == null) {
            throw new IllegalArgumentException("Statut manquant");
        }
        Candidature candidature = findById(id);
        candidature.setStatut(statut);
        if (commentaireRH != null) {
            candidature.setCommentaireRH(commentaireRH);
        }
        if (statut == StatutCandidature.ENTRETIEN) {
            candidature.setDateEntretien(
                    candidature.getDateEntretien() != null ? candidature.getDateEntretien() : java.time.LocalDate.now()
            );
            candidature.setDateValidation(null);
        } else {
            candidature.setDateEntretien(null);
        }

        if (statut == StatutCandidature.ACCEPTEE) {
            candidature.setDateValidation(java.time.LocalDate.now());
        } else {
            candidature.setDateValidation(null);
        }
        return candidatureRepository.save(candidature);
    }
}
