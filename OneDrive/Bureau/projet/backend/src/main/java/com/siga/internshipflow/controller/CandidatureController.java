package com.siga.internshipflow.controller;

import com.siga.internshipflow.dto.CandidatureRequest;
import com.siga.internshipflow.model.Candidature;
import com.siga.internshipflow.model.Candidature.StatutCandidature;
import com.siga.internshipflow.service.CandidatureService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidatures")
@Validated
public class CandidatureController {

    private final CandidatureService candidatureService;

    public CandidatureController(CandidatureService candidatureService) {
        this.candidatureService = candidatureService;
    }

    @PostMapping
    public ResponseEntity<Candidature> create(@RequestBody @Validated CandidatureRequest request) {
        Candidature created = candidatureService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<Candidature> list(@RequestParam(name = "statut", required = false) StatutCandidature statut) {
        if (statut != null) {
            return candidatureService.findByStatut(statut);
        }
        return candidatureService.findAll();
    }

    @GetMapping("/{id}")
    public Candidature get(@PathVariable Long id) {
        return candidatureService.findById(id);
    }

    @PatchMapping("/{id}/statut")
    public Candidature updateStatut(@PathVariable Long id,
                                    @RequestParam StatutCandidature statut,
                                    @RequestParam(required = false) String commentaireRH) {
        return candidatureService.updateStatut(id, statut, commentaireRH);
    }
}

