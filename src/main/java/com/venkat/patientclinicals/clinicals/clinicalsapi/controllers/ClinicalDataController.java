package com.venkat.patientclinicals.clinicals.clinicalsapi.controllers;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.venkat.patientclinicals.clinicals.clinicalsapi.models.ClinicalData;
import com.venkat.patientclinicals.clinicals.clinicalsapi.models.Patient;
import com.venkat.patientclinicals.clinicals.clinicalsapi.repositories.ClinicalDataJPARepository;
import com.venkat.patientclinicals.clinicals.clinicalsapi.repositories.PatientJPARepository;

@RestController
@RequestMapping("/api/clinical-data")
public class ClinicalDataController {

    @Autowired
    private ClinicalDataJPARepository clinicalDataRepository;

    @Autowired
    private PatientJPARepository patientRepository;

    // Get all clinical data
    @GetMapping
    public ResponseEntity<List<ClinicalData>> getAllClinicalData() {
        List<ClinicalData> clinicalData = clinicalDataRepository.findAll();
        return ResponseEntity.ok(clinicalData);
    }

    // Get clinical data by ID
    @GetMapping("/{id}")
    public ResponseEntity<ClinicalData> getClinicalDataById(@PathVariable Long id) {
        Optional<ClinicalData> clinicalData = clinicalDataRepository.findById(id);
        if (clinicalData.isPresent()) {
            return ResponseEntity.ok(clinicalData.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Get clinical data by patient ID
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<ClinicalData>> getClinicalDataByPatientId(@PathVariable Long patientId) {
        List<ClinicalData> clinicalData = clinicalDataRepository.findByPatientId(patientId);
        return ResponseEntity.ok(clinicalData);
    }

    // Create new clinical data
    @PostMapping
    public ResponseEntity<ClinicalData> createClinicalData(@RequestParam Long patientId,
                                                          @RequestParam String componentName,
                                                          @RequestParam String componentValue,
                                                          @RequestParam Timestamp measuredDateTime) {
        try {
            Optional<Patient> patient = patientRepository.findById(patientId);
            if (!patient.isPresent()) {
                return ResponseEntity.badRequest().build();
            }

            ClinicalData clinicalData = new ClinicalData(componentName, componentValue, measuredDateTime);
            clinicalData.setPatient(patient.get());

            ClinicalData savedClinicalData = clinicalDataRepository.save(clinicalData);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedClinicalData);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Update clinical data
    @PutMapping("/{id}")
    public ResponseEntity<ClinicalData> updateClinicalData(@PathVariable Long id,
                                                          @RequestParam(required = false) String componentName,
                                                          @RequestParam(required = false) String componentValue,
                                                          @RequestParam(required = false) Timestamp measuredDateTime) {
        Optional<ClinicalData> optionalClinicalData = clinicalDataRepository.findById(id);
        if (optionalClinicalData.isPresent()) {
            ClinicalData clinicalData = optionalClinicalData.get();

            if (componentName != null) {
                clinicalData.setComponentName(componentName);
            }
            if (componentValue != null) {
                clinicalData.setComponentValue(componentValue);
            }
            if (measuredDateTime != null) {
                clinicalData.setMeasuredDateTime(measuredDateTime);
            }

            ClinicalData updatedClinicalData = clinicalDataRepository.save(clinicalData);
            return ResponseEntity.ok(updatedClinicalData);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete clinical data
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClinicalData(@PathVariable Long id) {
        Optional<ClinicalData> clinicalData = clinicalDataRepository.findById(id);
        if (clinicalData.isPresent()) {
            clinicalDataRepository.delete(clinicalData.get());
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}