package com.siga.internshipflow.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String destinataire; // Email ou Keycloak ID

    @Column(nullable = false, length = 500)
    private String message;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TypeNotification type;

    @Column(name = "date_envoi")
    private LocalDateTime dateEnvoi;

    @Column(nullable = false)
    private Boolean lu = false;

    @Column(name = "candidature_id")
    private Long candidatureId;

    @PrePersist
    protected void onCreate() {
        dateEnvoi = LocalDateTime.now();
    }

    public enum TypeNotification {
        NOUVELLE_CANDIDATURE,
        VALIDATION_RH,
        ENTRETIEN_PLANIFIE,
        CANDIDATURE_ACCEPTEE,
        CANDIDATURE_REJETEE,
        STAGE_DEMARRE,
        RAPPORT_DEPOSE,
        ATTESTATION_GENEREE
    }
}
