package com.example.hospital.controller;

import com.example.hospital.dto.PatientRequestDTO;
import com.example.hospital.dto.PatientResponseDTO;
import com.example.hospital.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }


    @PostMapping
    public PatientResponseDTO addPatient(@RequestBody PatientRequestDTO patientRequestDTO) {
        return patientService.addPatient(patientRequestDTO);
    }


    @GetMapping
    public List<PatientResponseDTO> getAllPatients() {
        return patientService.getAllPatients();
    }


    @GetMapping("/{id}")
    public PatientResponseDTO getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }


    @PutMapping("/{id}")
    public PatientResponseDTO updatePatient(@PathVariable Long id, @RequestBody PatientRequestDTO patientRequestDTO) {
        return patientService.updatePatient(id, patientRequestDTO);
    }


    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id) {
        return patientService.deletePatientById(id);
    }
}
