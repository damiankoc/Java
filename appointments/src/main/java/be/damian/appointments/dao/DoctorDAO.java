package be.damian.appointments.dao;

import be.damian.appointments.entity.Doctor;
import be.damian.appointments.repository.DoctorRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component // bean Spring injecté dans DoctorService
public class DoctorDAO {

    private final DoctorRepository doctorRepository;

    public DoctorDAO(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    // Create/Update (JPA décide selon id null ou non)
    public Doctor save(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    // Read (retourne Optional -> le Service gère NotFound)
    public Optional<Doctor> findById(Long id) {
        return doctorRepository.findById(id);
    }

    // Read all
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }

    // Delete (attention: deleteById ne throw pas si l'id n'existe pas, selon config)
    public void deleteById(Long id) {
        doctorRepository.deleteById(id);
    }
}
