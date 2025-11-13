package com.example.hospital.controller;

import com.example.hospital.dto.AppointmentRequestDTO;
import com.example.hospital.dto.AppointmentResponseDTO;
import com.example.hospital.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }


    @PostMapping
    public AppointmentResponseDTO addAppointment(@RequestBody AppointmentRequestDTO dto) {
        return appointmentService.addAppointment(dto);
    }


    @GetMapping
    public List<AppointmentResponseDTO> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }


    @GetMapping("/{id}")
    public AppointmentResponseDTO getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id);
    }


    @PutMapping("/{id}")
    public AppointmentResponseDTO updateAppointment(@PathVariable Long id, @RequestBody AppointmentRequestDTO dto) {
        return appointmentService.updateAppointment(id, dto);
    }


    @DeleteMapping("/{id}")
    public String deleteAppointment(@PathVariable Long id) {
        return appointmentService.deleteAppointment(id);
    }


    @GetMapping("/doctor/{doctorId}")
    public List<AppointmentResponseDTO> getAppointmentsByDoctor(@PathVariable Long doctorId) {
        return appointmentService.getAppointmentsByDoctor(doctorId);
    }


    @GetMapping("/patient/{patientId}")
    public List<AppointmentResponseDTO> getAppointmentsByPatient(@PathVariable Long patientId) {
        return appointmentService.getAppointmentsByPatient(patientId);
    }


    @GetMapping("/upcoming")
    public List<AppointmentResponseDTO> getUpcomingAppointments() {
        return appointmentService.getUpcomingAppointments();
    }
}


