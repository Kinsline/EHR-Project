package com.example.Ehr.controller;

import com.example.Ehr.DTO.TelemedicineDTO;
import com.example.Ehr.Entity.TelemedicineSession;
import com.example.Ehr.service.TelemedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/telemedicineSession")
public class TelemedicineController {

    private final TelemedicineService telemedicineService;

    // START SESSION
    @PostMapping("/start")
    public ResponseEntity<TelemedicineSession> startSession(
            @RequestParam Long doctorId,
            @RequestParam Long patientId) {

        return ResponseEntity.ok(
                telemedicineService.startSession(doctorId, patientId)
        );
    }

    // END SESSION
    @PostMapping("/end")
    public ResponseEntity<String> endSession(@RequestParam Long sessionId) {
        telemedicineService.endSession(sessionId);
        return ResponseEntity.ok("Session ended successfully");
    }

    // HISTORY (DTO RESPONSE)
    @GetMapping("/history")
    public ResponseEntity<List<TelemedicineDTO>> getHistory(@RequestParam Long userId) {
        return ResponseEntity.ok(telemedicineService.getHistory(userId));
    }
}