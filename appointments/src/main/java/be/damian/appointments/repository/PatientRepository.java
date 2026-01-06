package be.damian.appointments.repository;

import be.damian.appointments.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository Spring Data JPA pour Patient.
 */
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Utile si tu veux vérifier l'unicité de l'email côté service (avant save)
    Optional<Patient> findByEmailIgnoreCase(String email);

    // Utile pour un check rapide (moins coûteux à mapper qu'un findBy...)
    boolean existsByEmailIgnoreCase(String email);
}
