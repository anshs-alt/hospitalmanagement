package com.example.hospital.service;

import com.example.hospital.dto.PatientRequestDTO;
import com.example.hospital.dto.PatientResponseDTO;
import com.example.hospital.entity.Patient;
import com.example.hospital.mapper.MapperUtil;
import com.example.hospital.repository.PatientRepository;
import com.example.hospital.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    public PatientService(PatientRepository patientRepository,
                          AppointmentRepository appointmentRepository) {
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
    }


    public PatientResponseDTO addPatient(PatientRequestDTO dto) {
        Patient patient = MapperUtil.toPatientEntity(dto);
        Patient savedPatient = patientRepository.save(patient);
        return MapperUtil.toPatientResponseDTO(savedPatient, 0);
    }


    public List<PatientResponseDTO> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(patient -> {
                    long appointmentCount = appointmentRepository.findAll().stream()
                            .filter(a -> a.getPatient() != null && a.getPatient().getId().equals(patient.getId()))
                            .count();
                    return MapperUtil.toPatientResponseDTO(patient, appointmentCount);
                })
                .collect(Collectors.toList());
    }


    public PatientResponseDTO getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + id));

        long appointmentCount = appointmentRepository.findAll().stream()
                .filter(a -> a.getPatient() != null && a.getPatient().getId().equals(id))
                .count();

        return MapperUtil.toPatientResponseDTO(patient, appointmentCount);
    }


    public PatientResponseDTO updatePatient(Long id, PatientRequestDTO dto) {
        Patient existing = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + id));

        existing.setName(dto.getName());
        existing.setAge(dto.getAge());
        existing.setGender(dto.getGender());
        existing.setBloodGroup(dto.getBloodGroup());
        existing.setPhoneNumber(dto.getPhoneNumber());
        existing.setAddress(dto.getAddress());

        Patient updated = patientRepository.save(existing);

        long appointmentCount = appointmentRepository.findAll().stream()
                .filter(a -> a.getPatient() != null && a.getPatient().getId().equals(id))
                .count();

        return MapperUtil.toPatientResponseDTO(updated, appointmentCount);
    }


    public String deletePatientById(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new RuntimeException("Patient not found with ID: " + id);
        }
        patientRepository.deleteById(id);
        return "Patient with ID " + id + " deleted successfully.";
    }
}
