package com.venkat.patientclinicals.clinicals.clinicalsapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.venkat.patientclinicals.clinicals.clinicalsapi.models.ClinicalData;

import java.util.List;

@Repository
public interface ClinicalDataJPARepository extends JpaRepository<ClinicalData, Long> {
    List<ClinicalData> findByPatientId(Long patientId);
}