package com.ctsm.clinical_assistant.controller;

import com.ctsm.clinical_assistant.entity.ClinicalTrial;
import com.ctsm.clinical_assistant.repository.ClinicalTrialRepository;
import com.ctsm.clinical_assistant.service.AiService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/protocols")
public class ProtocolController {

    @Autowired
    private AiService aiService;

    @Autowired
    private ClinicalTrialRepository repository;

    @PostMapping("/upload")
    public ResponseEntity<ClinicalTrial> uploadProtocol(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        try {
            // 1. Extraire le texte brut du PDF
            String extractedText = aiService.parsePdfWithAi(file);

            // 2. Demander au LLM d'extraire les informations structurées
            JsonNode aiInfo = aiService.extractInfoWithAi(extractedText);

            // 3. Créer l'entité et remplir les champs
            ClinicalTrial trial = new ClinicalTrial();
            trial.setOriginalFileName(file.getOriginalFilename());
            trial.setStatus("COMPLETED");
            trial.setExtractedText(extractedText);

            // On récupère les valeurs du JSON (avec des valeurs par défaut si le champ est null)
            trial.setTitle(aiInfo.has("title") ? aiInfo.get("title").asText() : "Titre non trouvé");
            trial.setPhase(aiInfo.has("phase") ? aiInfo.get("phase").asText() : "Phase inconnue");
            trial.setIndication(aiInfo.has("indication") ? aiInfo.get("indication").asText() : "Indication inconnue");

            // 4. Sauvegarder en base
            ClinicalTrial savedTrial = repository.save(trial);

            return ResponseEntity.ok(savedTrial);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}