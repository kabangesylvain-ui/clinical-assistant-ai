package com.ctsm.clinical_assistant.controller;

import com.ctsm.clinical_assistant.entity.ClinicalTrial;
import com.ctsm.clinical_assistant.repository.ClinicalTrialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trials")
public class ClinicalTrialController {

    @Autowired
    private ClinicalTrialRepository repository;

    // Endpoint pour créer un essai de test
    @GetMapping("/test")
    public ClinicalTrial createTestTrial() {
        ClinicalTrial trial = new ClinicalTrial();
        trial.setTitle("Étude de test sur le diabète");
        trial.setPhase("Phase II");
        trial.setIndication("Diabète de type 2");
        trial.setStatus("COMPLETED");
        trial.setOriginalFileName("protocole_test.pdf");
        return repository.save(trial);
    }

    // Endpoint pour lire tous les essais
    @GetMapping
    public List<ClinicalTrial> getAllTrials() {
        return repository.findAll();
    }
}