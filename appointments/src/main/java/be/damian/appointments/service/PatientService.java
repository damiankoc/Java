package be.damian.appointments.service;

import be.damian.appointments.common.exception.NotFoundException;
import be.damian.appointments.dao.PatientDAO;
import be.damian.appointments.dto.PatientRequestDTO;
import be.damian.appointments.dto.PatientResponseDTO;
import be.damian.appointments.entity.Patient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientDAO patientDAO;

    public PatientService(PatientDAO patientDAO) {
        this.patientDAO = patientDAO;
    }

    public PatientResponseDTO create(PatientRequestDTO dto) {
        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setEmail(dto.getEmail());

        Patient saved = patientDAO.save(patient);
        return toResponseDTO(saved);
    }

    public List<PatientResponseDTO> findAll() {
        return patientDAO.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public PatientResponseDTO findById(Long id) {
        Patient patient = patientDAO.findById(id)
                .orElseThrow(() -> new NotFoundException("Patient not found"));
        return toResponseDTO(patient);
    }

    // Correction: 404 si le patient n'existe pas
    public void delete(Long id) {
        patientDAO.findById(id)
                .orElseThrow(() -> new NotFoundException("Patient not found"));
        patientDAO.deleteById(id);
    }

    private PatientResponseDTO toResponseDTO(Patient patient) {
        PatientResponseDTO dto = new PatientResponseDTO();
        dto.setId(patient.getId());
        dto.setName(patient.getName());
        dto.setEmail(patient.getEmail());
        return dto;
    }

    public PatientResponseDTO update(Long id, PatientRequestDTO dto) {
        Patient patient = patientDAO.findById(id)
                .orElseThrow(() -> new NotFoundException("Patient not found"));

        patient.setName(dto.getName());
        patient.setEmail(dto.getEmail());

        Patient saved = patientDAO.save(patient);
        return toResponseDTO(saved);
    }
}
