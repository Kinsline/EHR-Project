package com.example.Ehr.Repository;

import com.example.Ehr.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepo extends JpaRepository <Patient,Long> {
}
