package com.example.Ehr.Repository;

import com.example.Ehr.Entity.TelemedicineSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TelemedicineRepo extends JpaRepository<TelemedicineSession,Long> {
    List<TelemedicineSession> findByDoctorIdOrPatientId(Long doctorId, Long patientId);

}
