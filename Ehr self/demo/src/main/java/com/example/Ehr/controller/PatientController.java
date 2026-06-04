package com.example.Ehr.controller;

import com.example.Ehr.Entity.Patient;
import com.example.Ehr.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    // CREATE PATIENT
    @PostMapping("/register")
    public ResponseEntity<?> create(@RequestBody Patient patient) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(patientService.create(patient));
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getPatient(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.get(id));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(patientService.getAll());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        patientService.delete(id);
        return ResponseEntity.ok("Patient deleted successfully: " + id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody Patient update) {
        return ResponseEntity.ok(patientService.update(id, update));
    }
}