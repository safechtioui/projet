package com.siga.internshipflow.controller;

import com.siga.internshipflow.dto.AttestationRequest;
import com.siga.internshipflow.model.Attestation;
import com.siga.internshipflow.service.AttestationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attestations")
@Validated
public class AttestationController {

    private final AttestationService attestationService;

    public AttestationController(AttestationService attestationService) {
        this.attestationService = attestationService;
    }

    @PostMapping
    public ResponseEntity<Attestation> generate(@RequestBody @Validated AttestationRequest request) {
        Attestation generated = attestationService.generate(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(generated);
    }

    @GetMapping
    public List<Attestation> list() {
        return attestationService.findAll();
    }
}

