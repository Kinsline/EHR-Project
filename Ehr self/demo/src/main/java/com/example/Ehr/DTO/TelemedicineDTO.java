package com.example.Ehr.DTO;

import lombok.Data;

@Data
public class TelemedicineDTO {
    private Long id;
    private Long doctorId;
    private Long patientId;
    private String status;
}