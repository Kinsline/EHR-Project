package com.example.Ehr.service;


import com.example.Ehr.Entity.MedicalRecords;
import com.example.Ehr.Repository.MedicalRecordRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {

    private final MedicalRecordRepo medicalRecordRepo;

    public MedicalRecords create(MedicalRecords medicalRecords){
        return medicalRecordRepo.save(medicalRecords);
    }

    public void delete(Long id){
        MedicalRecords medicalRecords = medicalRecordRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("Medical Record deleted" +id));
                medicalRecordRepo.delete(medicalRecords);
    }
    public MedicalRecords updated(Long id, MedicalRecords updatedRecords) {

        MedicalRecords existing = medicalRecordRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Medical record not found with id: " + id));

        if (updatedRecords.getDiagnosis() != null)
            existing.setDiagnosis(updatedRecords.getDiagnosis());

        if (updatedRecords.getMedications() != null)
            existing.setMedications(updatedRecords.getMedications());

        if (updatedRecords.getLabResults() != null)
            existing.setLabResults(updatedRecords.getLabResults());

        if (updatedRecords.getRecordDate() != null)
            existing.setRecordDate(updatedRecords.getRecordDate());

        return medicalRecordRepo.save(existing);
    }
}

