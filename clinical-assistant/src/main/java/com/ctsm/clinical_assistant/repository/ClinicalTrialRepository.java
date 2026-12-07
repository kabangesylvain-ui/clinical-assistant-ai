package com.ctsm.clinical_assistant.repository;

import com.ctsm.clinical_assistant.entity.ClinicalTrial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClinicalTrialRepository extends JpaRepository<ClinicalTrial, Long> {
}