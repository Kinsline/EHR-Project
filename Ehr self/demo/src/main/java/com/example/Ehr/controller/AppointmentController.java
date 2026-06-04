package com.example.Ehr.controller;


import com.example.Ehr.Entity.Appointment;
import com.example.Ehr.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequiredArgsConstructor
@RequestMapping("/Api/Appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;
@PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody Appointment appointment){
        return ResponseEntity.ok(appointmentService.create(appointment));
    }
@GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable long id){
        return ResponseEntity.ok(appointmentService.get(id));
    }
    @PutMapping("/{id}")
public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Appointment update){
        return ResponseEntity.ok(appointmentService.update(id,update));
    }
    @DeleteMapping("/{id}")
    public  ResponseEntity<?> delete(@PathVariable Long id){
    appointmentService.delete(id);
    return ResponseEntity.ok("Appointment Deleted"+id);
    }
}
