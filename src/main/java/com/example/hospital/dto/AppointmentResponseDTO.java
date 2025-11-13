package com.example.hospital.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter

public class AppointmentResponseDTO {
    private LocalDateTime appointmentDate;
    private String description;
    private String patientName;
    private String doctorName;

}
