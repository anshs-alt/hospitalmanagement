package com.example.hospital.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data

public class DoctorRequestDTO {
    private Long name;
    private String phoneNumber;
    private String specialization;


}
