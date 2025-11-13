package com.example.hospital.mapper;

import com.example.hospital.dto.*;
import com.example.hospital.entity.*;

public class MapperUtil {

    //Convert Doctor → DoctorResponseDTO
    public static DoctorResponseDTO toDoctorResponseDTO(Doctor doctor) {
        DoctorResponseDTO dto = new DoctorResponseDTO();
        dto.setId(doctor.getId());
        dto.setDoctorName(doctor.getName()); // Mapping field name difference
        dto.setPhoneNumber(doctor.getPhoneNumber());
        dto.setSpecialization(doctor.getSpecialization());
        return dto;
    }

    //Convert DoctorRequestDTO → Doctor
    public static Doctor toDoctorEntity(DoctorRequestDTO dto) {
        Doctor doctor = new Doctor();
        doctor.setName(String.valueOf(dto.getName()));
        doctor.setPhoneNumber(dto.getPhoneNumber());
        doctor.setSpecialization(dto.getSpecialization());
        return doctor;
    }

    //Convert Patient → PatientResponseDTO
    public static PatientResponseDTO toPatientResponseDTO(Patient patient, long appointmentCount) {
        PatientResponseDTO dto = new PatientResponseDTO();
        dto.setId(patient.getId());
        dto.setName(patient.getName());
        dto.setAge(patient.getAge());
        dto.setGender(patient.getGender());
        dto.setBloodGroup(patient.getBloodGroup());
        dto.setPhoneNumber(patient.getPhoneNumber());
        dto.setAddress(patient.getAddress());
        return dto;
    }

    //Convert PatientRequestDTO → Patient
    public static Patient toPatientEntity(PatientRequestDTO dto) {
        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setBloodGroup(dto.getBloodGroup());
        patient.setPhoneNumber(dto.getPhoneNumber());
        patient.setAddress(dto.getAddress());
        return patient;
    }

    //Convert Appointment → AppointmentResponseDTO
    public static AppointmentResponseDTO toAppointmentResponseDTO(Appointment appointment) {
        AppointmentResponseDTO dto = new AppointmentResponseDTO();
        dto.setAppointmentDate(appointment.getAppointmentDate());
        dto.setDescription(appointment.getDescription());

        if (appointment.getDoctor() != null)
            dto.setDoctorName(appointment.getDoctor().getName());

        if (appointment.getPatient() != null)
            dto.setPatientName(appointment.getPatient().getName());

        return dto;
    }

    //AppointmentRequestDTO → Appointment
    public static Appointment toAppointmentEntity(AppointmentRequestDTO dto, Doctor doctor, Patient patient) {
        Appointment appointment = new Appointment();
        appointment.setAppointmentDate(dto.getAppointmentDate());
        appointment.setDescription(dto.getDescription());
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        return appointment;
    }
}
