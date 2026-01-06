package be.damian.appointments.repository;

import be.damian.appointments.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository Spring Data JPA pour Doctor.
 * CRUD auto: save, findById, findAll, deleteById, ...
 */
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    // Ajoute ici des méthodes dérivées si besoin (ex: findBySpecialtyIgnoreCase)
}
