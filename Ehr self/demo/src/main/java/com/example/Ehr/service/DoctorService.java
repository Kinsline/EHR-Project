package com.example.Ehr.service;

import com.example.Ehr.Entity.Doctor;
import com.example.Ehr.Entity.User;
import com.example.Ehr.Repository.DoctorRepo;
import com.example.Ehr.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepo doctorRepo;
    private final UserRepo userRepo;

    // ✅ CREATE DOCTOR (IMPORTANT FIXED VERSION)
    public Doctor create(Doctor doctor) {

        Long userId = doctor.getUser().getId();

        // fetch real user from DB
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        // attach managed entity
        doctor.setUser(user);

        return doctorRepo.save(doctor);
    }

    // ✅ GET ALL DOCTORS
    public List<Doctor> getAll() {
        return doctorRepo.findAll();
    }

    // ✅ GET DOCTOR BY ID
    public Doctor getById(Long id) {
        return doctorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));
    }

    // ✅ DELETE DOCTOR
    public void delete(Long id) {
        doctorRepo.deleteById(id);
    }
}