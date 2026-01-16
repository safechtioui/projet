package com.siga.internshipflow.service;

import com.siga.internshipflow.dto.StageUpdateRequest;
import com.siga.internshipflow.model.Candidature;
import com.siga.internshipflow.model.Stage;
import com.siga.internshipflow.repository.CandidatureRepository;
import com.siga.internshipflow.repository.StageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class StageService {

    private final StageRepository stageRepository;
    private final CandidatureRepository candidatureRepository;

    public StageService(StageRepository stageRepository, CandidatureRepository candidatureRepository) {
        this.stageRepository = stageRepository;
        this.candidatureRepository = candidatureRepository;
    }

    public Stage createFromCandidature(Long candidatureId, StageUpdateRequest request) {
        if (candidatureId == null) {
            throw new IllegalArgumentException("Identifiant candidature manquant");
        }
        Objects.requireNonNull(request, "Requête stage invalide");
        Candidature candidature = candidatureRepository.findById(candidatureId)
                .orElseThrow(() -> new IllegalArgumentException("Candidature introuvable"));

        Stage stage = new Stage();
        stage.setCandidature(candidature);
        stage.setDateDebut(request.dateDebut());
        stage.setDateFin(request.dateFin());
        stage.setSujet(request.sujet());
        stage.setSuperviseurNom(request.superviseurNom());
        stage.setSuperviseurEmail(request.superviseurEmail());
        stage.setCommentaires(request.commentaires());
        stage.setStatut(request.statut());
        candidature.setStage(stage);
        return stageRepository.save(stage);
    }

    public Stage updateStage(Long id, StageUpdateRequest request) {
        if (id == null) {
            throw new IllegalArgumentException("Identifiant stage manquant");
        }
        Objects.requireNonNull(request, "Requête stage invalide");
        Stage stage = stageRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Stage introuvable"));

        if (request.dateDebut() != null && request.dateFin() != null && request.dateDebut().isAfter(request.dateFin())) {
            throw new IllegalArgumentException("Date début après date fin");
        }
        stage.setDateDebut(request.dateDebut());
        stage.setDateFin(request.dateFin());
        stage.setSujet(request.sujet());
        stage.setSuperviseurNom(request.superviseurNom());
        stage.setSuperviseurEmail(request.superviseurEmail());
        stage.setCommentaires(request.commentaires());
        stage.setStatut(request.statut());
        return stageRepository.save(stage);
    }

    @Transactional(readOnly = true)
    public List<Stage> findAll() {
        return stageRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Stage findById(Long id) {
        return stageRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Stage introuvable"));
    }
}
