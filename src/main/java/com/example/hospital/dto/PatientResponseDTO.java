package com.example.hospital.dto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatientResponseDTO {
    private Long id;
    private String name;
    private int age;
    private String gender;
    private String bloodGroup;
    private String phoneNumber;
    private String address;
}
