package com.example.hospital.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Data

public class DoctorResponseDTO {
    private String doctorName;
    private String phoneNumber;
    private String specialization;
    private Long id;
}
