package com.siga.internshipflow.dto;

import com.siga.internshipflow.model.Stage.StatutStage;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record StageUpdateRequest(
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin,
        String sujet,
        String superviseurNom,
        String superviseurEmail,
        String commentaires,
        @NotNull StatutStage statut
) {
}

