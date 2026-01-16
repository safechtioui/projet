package com.siga.internshipflow.service;

import com.siga.internshipflow.dto.AttestationRequest;
import com.siga.internshipflow.model.Attestation;
import com.siga.internshipflow.model.Stage;
import com.siga.internshipflow.repository.AttestationRepository;
import com.siga.internshipflow.repository.StageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AttestationService {

    private final AttestationRepository attestationRepository;
    private final StageRepository stageRepository;

    public AttestationService(AttestationRepository attestationRepository, StageRepository stageRepository) {
        this.attestationRepository = attestationRepository;
        this.stageRepository = stageRepository;
    }

    public Attestation generate(AttestationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Requête attestation invalide");
        }
        if (request.stageId() == null) {
            throw new IllegalArgumentException("Identifiant de stage manquant");
        }
        if (request.type() == null) {
            throw new IllegalArgumentException("Type d'attestation manquant");
        }
        Stage stage = stageRepository.findById(request.stageId())
                .orElseThrow(() -> new IllegalArgumentException("Stage introuvable"));

        Attestation.TypeAttestation type = request.type();
        attestationRepository.findByStage_IdAndType(stage.getId(), type)
                .ifPresent(a -> { throw new IllegalStateException("Attestation déjà générée pour ce stage et type"); });

        Attestation attestation = new Attestation();
        attestation.setStage(stage);
        attestation.setType(request.type());
        attestation.setDateGeneration(LocalDateTime.now());
        attestation.setPdfPath("/attestations/" + stage.getId() + "-" + request.type() + ".pdf");
        return attestationRepository.save(attestation);
    }

    @Transactional(readOnly = true)
    public List<Attestation> findAll() {
        return attestationRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Attestation> findByStageAndType(Long stageId, Attestation.TypeAttestation type) {
        if (stageId == null) {
            throw new IllegalArgumentException("Identifiant de stage manquant");
        }
        if (type == null) {
            throw new IllegalArgumentException("Type d'attestation manquant");
        }
        return attestationRepository.findByStage_IdAndType(stageId, type);
    }
}
