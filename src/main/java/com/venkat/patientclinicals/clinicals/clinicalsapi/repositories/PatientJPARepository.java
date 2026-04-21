package com.venkat.patientclinicals.clinicals.clinicalsapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.venkat.patientclinicals.clinicals.clinicalsapi.models.Patient;

@Repository
public interface PatientJPARepository extends JpaRepository<Patient, Long> {
    // Custom query methods can be added here if needed
}