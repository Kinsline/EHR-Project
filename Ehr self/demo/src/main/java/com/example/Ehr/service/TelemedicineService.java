package com.example.Ehr.service;

import com.example.Ehr.DTO.TelemedicineDTO;
import com.example.Ehr.Entity.Doctor;
import com.example.Ehr.Entity.Patient;
import com.example.Ehr.Entity.TelemedicineSession;
import com.example.Ehr.Repository.DoctorRepo;
import com.example.Ehr.Repository.PatientRepo;
import com.example.Ehr.Repository.TelemedicineRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TelemedicineService {

    private final TelemedicineRepo telemedicineRepo;
    private final DoctorRepo doctorRepo;
    private final PatientRepo patientRepo;

    // START SESSION
    public TelemedicineSession startSession(Long doctorId, Long patientId) {

        Doctor doctor = doctorRepo.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not available"));

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not available"));

        TelemedicineSession session = new TelemedicineSession();
        session.setDoctor(doctor);
        session.setPatient(patient);
        session.setStartTime(LocalDateTime.now());
        session.setActive(true);

        return telemedicineRepo.save(session);
    }

    // END SESSION
    public void endSession(Long sessionId) {

        TelemedicineSession session = telemedicineRepo.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        if (!session.isActive()) {
            throw new RuntimeException("Session already ended");
        }

        session.setActive(false);
        session.setEndTime(LocalDateTime.now());

        telemedicineRepo.save(session);
    }

    // HISTORY (ENTITY → DTO)
    public List<TelemedicineDTO> getHistory(Long userId) {

        List<TelemedicineSession> sessions =
                telemedicineRepo.findByDoctorIdOrPatientId(userId, userId);

        return sessions.stream().map(session -> {

            TelemedicineDTO dto = new TelemedicineDTO();
            dto.setId(session.getId());
            dto.setDoctorId(session.getDoctor().getId());
            dto.setPatientId(session.getPatient().getId());

            // FIXED LINE
            dto.setStatus(session.isActive() ? "ACTIVE" : "ENDED");

            return dto;

        }).toList();
    }
}