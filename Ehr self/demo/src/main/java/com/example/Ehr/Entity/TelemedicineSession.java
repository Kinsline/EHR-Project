package com.example.Ehr.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.engine.FetchTiming;

import java.time.LocalDateTime;

@Entity
@Table(name="telemedicine_sessions")
@Getter
@Setter
public class TelemedicineSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private boolean active;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="patient_id")
    private Patient patient;

    @ManyToOne(fetch= FetchType.LAZY)
    @JoinColumn(name ="doctor_id")
    private Doctor doctor;



}
