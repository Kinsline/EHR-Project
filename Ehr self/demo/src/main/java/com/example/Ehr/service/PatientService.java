package com.example.Ehr.service;

import com.example.Ehr.Entity.Patient;
import com.example.Ehr.Entity.User;
import com.example.Ehr.Repository.PatientRepo;
import com.example.Ehr.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepo patientRepo;
    private final UserRepo userRepo;

    public Patient create(Patient patient){

        if (patient.getUser() == null || patient.getUser().getId() == null) {
            throw new RuntimeException("User ID is required for Patient");
        }

        User user = userRepo.findById(patient.getUser().getId())
                .orElseThrow(() -> new RuntimeException(
                        "User not found with id: " + patient.getUser().getId()));

        patient.setUser(user); // 🔥 IMPORTANT FIX

        return patientRepo.save(patient);
    }

    public Patient get(Long id){
        return patientRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient Not Found"));
    }

    public List<Patient> getAll(){
        return patientRepo.findAll();
    }

    public void delete(Long id){
        patientRepo.deleteById(id);
    }

    public Patient update(Long id, Patient update){
        Patient patient = get(id);

        if(update.getName() != null)
            patient.setName(update.getName());

        if(update.getGender() != null)
            patient.setGender(update.getGender());

        if(update.getDob() != null)
            patient.setDob(update.getDob());

        if(update.getPhone() != null)
            patient.setPhone(update.getPhone());

        return patientRepo.save(patient);
    }
}