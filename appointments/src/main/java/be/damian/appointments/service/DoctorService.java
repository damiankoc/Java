package be.damian.appointments.service;

import be.damian.appointments.common.exception.NotFoundException;
import be.damian.appointments.dao.DoctorDAO;
import be.damian.appointments.dto.DoctorRequestDTO;
import be.damian.appointments.dto.DoctorResponseDTO;
import be.damian.appointments.entity.Doctor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // bean Spring: logique métier Doctors
public class DoctorService {

    private final DoctorDAO doctorDAO;

    public DoctorService(DoctorDAO doctorDAO) {
        this.doctorDAO = doctorDAO;
    }

    // Create: DTO -> Entity -> save -> DTO
    public DoctorResponseDTO create(DoctorRequestDTO dto) {
        Doctor doctor = new Doctor();
        doctor.setName(dto.getName());
        doctor.setSpecialty(dto.getSpecialty());

        Doctor saved = doctorDAO.save(doctor);
        return toResponseDTO(saved);
    }

    // Read all
    public List<DoctorResponseDTO> findAll() {
        return doctorDAO.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList(); // si Java < 16: .collect(Collectors.toList())
    }

    // Read by id (404 si absent)
    public DoctorResponseDTO findById(Long id) {
        Doctor doctor = doctorDAO.findById(id)
                .orElseThrow(() -> new NotFoundException("Doctor not found"));
        return toResponseDTO(doctor);
    }

    // Delete (correction: renvoyer 404 si id inexistant)
    public void delete(Long id) {
        doctorDAO.findById(id)
                .orElseThrow(() -> new NotFoundException("Doctor not found"));
        doctorDAO.deleteById(id);
    }

    // Mapper Entity -> ResponseDTO (évite de renvoyer l'entity directement)
    private DoctorResponseDTO toResponseDTO(Doctor doctor) {
        DoctorResponseDTO dto = new DoctorResponseDTO();
        dto.setId(doctor.getId());
        dto.setName(doctor.getName());
        dto.setSpecialty(doctor.getSpecialty());
        return dto;
    }

    // Update (404 si absent)
    public DoctorResponseDTO update(Long id, DoctorRequestDTO dto) {
        Doctor doctor = doctorDAO.findById(id)
                .orElseThrow(() -> new NotFoundException("Doctor not found"));

        doctor.setName(dto.getName());
        doctor.setSpecialty(dto.getSpecialty());

        Doctor saved = doctorDAO.save(doctor);
        return toResponseDTO(saved);
    }
}
