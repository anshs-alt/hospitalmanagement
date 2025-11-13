package com.example.hospital.service;

import com.example.hospital.dto.AppointmentRequestDTO;
import com.example.hospital.dto.AppointmentResponseDTO;
import com.example.hospital.entity.Appointment;
import com.example.hospital.entity.Doctor;
import com.example.hospital.entity.Patient;
import com.example.hospital.repository.AppointmentRepository;
import com.example.hospital.repository.DoctorRepository;
import com.example.hospital.repository.PatientRepository;
import com.example.hospital.mapper.MapperUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              DoctorRepository doctorRepository,
                              PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    public AppointmentResponseDTO addAppointment(AppointmentRequestDTO dto) {

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + dto.getDoctorId()));

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + dto.getPatientId()));


        List<Appointment> existingAppointments = appointmentRepository.findAll();
        for (Appointment a : existingAppointments) {
            if (a.getDoctor() != null &&
                    a.getDoctor().getId().equals(doctor.getId()) &&
                    a.getAppointmentDate() != null &&
                    a.getAppointmentDate().isEqual(dto.getAppointmentDate())) {
                throw new RuntimeException("Doctor already has an appointment at this time!");
            }
        }

        Appointment appointment = new Appointment();
        appointment.setAppointmentDate(dto.getAppointmentDate());
        appointment.setDescription(dto.getDescription());
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        Appointment saved = appointmentRepository.save(appointment);
        return MapperUtil.toAppointmentResponseDTO(saved);
    }


    public List<AppointmentResponseDTO> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(MapperUtil::toAppointmentResponseDTO)
                .collect(Collectors.toList());
    }


    public AppointmentResponseDTO getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));
        return MapperUtil.toAppointmentResponseDTO(appointment);
    }


    public AppointmentResponseDTO updateAppointment(Long id, AppointmentRequestDTO dto) {
        Appointment existing = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));

        existing.setAppointmentDate(dto.getAppointmentDate());
        existing.setDescription(dto.getDescription());

        Appointment updated = appointmentRepository.save(existing);
        return MapperUtil.toAppointmentResponseDTO(updated);
    }


    public String deleteAppointment(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new RuntimeException("Appointment not found with ID: " + id);
        }
        appointmentRepository.deleteById(id);
        return "Appointment with ID " + id + " has been cancelled successfully.";
    }


    public List<AppointmentResponseDTO> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findAll().stream()
                .filter(a -> a.getDoctor() != null && a.getDoctor().getId().equals(doctorId))
                .map(MapperUtil::toAppointmentResponseDTO)
                .collect(Collectors.toList());
    }


    public List<AppointmentResponseDTO> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findAll().stream()
                .filter(a -> a.getPatient() != null && a.getPatient().getId().equals(patientId))
                .map(MapperUtil::toAppointmentResponseDTO)
                .collect(Collectors.toList());
    }

    public List<AppointmentResponseDTO> getUpcomingAppointments() {
        LocalDateTime now = LocalDateTime.now();
        return appointmentRepository.findAll().stream()
                .filter(a -> a.getAppointmentDate() != null && a.getAppointmentDate().isAfter(now))
                .map(MapperUtil::toAppointmentResponseDTO)
                .collect(Collectors.toList());
    }
}

