package com.siga.internshipflow.controller;

import com.siga.internshipflow.dto.EtudiantRequest;
import com.siga.internshipflow.model.Etudiant;
import com.siga.internshipflow.service.EtudiantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
@Validated
public class EtudiantController {

    private final EtudiantService etudiantService;

    public EtudiantController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    @PostMapping
    public ResponseEntity<Etudiant> create(@RequestBody @Validated EtudiantRequest request) {
        Etudiant created = etudiantService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<Etudiant> list() {
        return etudiantService.findAll();
    }

    @GetMapping("/{id}")
    public Etudiant get(@PathVariable Long id) {
        return etudiantService.findById(id);
    }
}

