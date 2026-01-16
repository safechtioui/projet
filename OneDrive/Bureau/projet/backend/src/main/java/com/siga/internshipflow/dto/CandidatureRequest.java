package com.siga.internshipflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CandidatureRequest(
        @NotNull Long etudiantId,
        @NotBlank String sujetPFE,
        String description
) {
}

