package com.example.hospital.service;

import com.example.hospital.dto.DoctorRequestDTO;
import com.example.hospital.dto.DoctorResponseDTO;
import com.example.hospital.entity.Doctor;
import com.example.hospital.mapper.MapperUtil;
import com.example.hospital.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public DoctorResponseDTO addDoctor(DoctorRequestDTO dto) {
        Doctor doctor = MapperUtil.toDoctorEntity(dto);
        Doctor saved = doctorRepository.save(doctor);
        return MapperUtil.toDoctorResponseDTO(saved);
    }

    public List<DoctorResponseDTO> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(MapperUtil::toDoctorResponseDTO)
                .collect(Collectors.toList());
    }


    public DoctorResponseDTO getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + id));
        return MapperUtil.toDoctorResponseDTO(doctor);
    }


    public DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO dto) {
        Doctor existing = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + id));

        existing.setName(String.valueOf(dto.getName()));
        existing.setPhoneNumber(dto.getPhoneNumber());
        existing.setSpecialization(dto.getSpecialization());

        Doctor updated = doctorRepository.save(existing);
        return MapperUtil.toDoctorResponseDTO(updated);
    }


    public String deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new RuntimeException("Doctor not found with ID: " + id);
        }
        doctorRepository.deleteById(id);
        return "Doctor with ID " + id + " deleted successfully.";
    }
}



