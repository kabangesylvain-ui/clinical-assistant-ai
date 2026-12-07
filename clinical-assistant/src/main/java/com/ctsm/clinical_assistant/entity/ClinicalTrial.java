package com.ctsm.clinical_assistant.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "clinical_trials")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClinicalTrial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Le titre officiel de l'étude
    @Column(nullable = false)
    private String title;

    // La phase de l'étude (ex: Phase I, Phase II, etc.)
    private String phase;

    // La pathologie ciblée (ex: Diabète, Cancer, etc.)
    private String indication;

    // Le nom du fichier PDF d'origine
    private String originalFileName;

    // Le texte brut extrait du PDF
    @Column(columnDefinition = "TEXT")
    private String extractedText;

    // Statut du traitement (ex: PENDING, PROCESSING, COMPLETED, FAILED)
    private String status;

    // Date de création de l'enregistrement
    private LocalDateTime createdAt;

    // Date de la dernière modification
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}