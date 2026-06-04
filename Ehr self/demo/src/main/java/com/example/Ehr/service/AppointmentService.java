package com.example.Ehr.service;


import com.example.Ehr.Entity.Appointment;
import com.example.Ehr.Repository.AppointmentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    public AppointmentRepo appointmentRepo;

    public Appointment create(Appointment appointment){
        return appointmentRepo.save(appointment);
    }
    public Appointment get(long id){
        return appointmentRepo.findById(id)
                .orElseThrow(()->new RuntimeException("Appointment not found"));
    }
public List<Appointment>getAll(){
        return appointmentRepo.findAll();
    }
    public Appointment update(Long id, Appointment update) {

        Appointment appointment = get(id);

        appointment.setDate(update.getDate());
        appointment.setTime(update.getTime());
        appointment.setDoctor(update.getDoctor());
        appointment.setPatient(update.getPatient());
        appointment.setStatus(update.getStatus());

        return appointmentRepo.save(appointment);
    }

    // Delete
    public void delete(Long id) {
        Appointment appointment = get(id);
        appointmentRepo.delete(appointment);
    }
}