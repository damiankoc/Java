package be.damian.appointments.dao;

import be.damian.appointments.entity.Patient;
import be.damian.appointments.repository.PatientRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PatientDAO {

    private final PatientRepository patientRepository;

    public PatientDAO(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient save(Patient patient) {
        return patientRepository.save(patient);
    }

    public Optional<Patient> findById(Long id) {
        return patientRepository.findById(id);
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public void deleteById(Long id) {
        patientRepository.deleteById(id);
    }
}
