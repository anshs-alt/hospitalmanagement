package com.example.hospital.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter


public class AppointmentRequestDTO {
    private LocalDateTime appointmentDate;
    private String description;
    private Long patientId;
    private Long doctorId;
}
