package com.example.Ehr.controller;

import com.example.Ehr.Entity.MedicalRecords;
import com.example.Ehr.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/medical records")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    @PostMapping("/create")

    public ResponseEntity<?> register(@RequestBody MedicalRecords medicalRecords){
        return ResponseEntity.ok(medicalRecordService.create(medicalRecords));
    }
    @DeleteMapping("/{id}")

    public ResponseEntity<?> deleteRecord(@PathVariable Long id) {
        medicalRecordService.delete(id);
        return ResponseEntity.ok("Medical Record Deleted" + id);
    }
        @PutMapping("/{id}")
                public ResponseEntity<?> updatedMedicalRecord(@PathVariable Long id,@RequestBody MedicalRecords medicalRecords){
            return ResponseEntity.ok(medicalRecordService.updated(id,medicalRecords));

        }

    }
