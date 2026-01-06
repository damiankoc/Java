package be.damian.appointments.repository;

import be.damian.appointments.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository Spring Data JPA pour Appointment.
 * Contient souvent les queries "planning".
 */
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Liste des RDV d'un docteur
    List<Appointment> findByDoctorId(Long doctorId);

    // Liste des RDV d'un patient
    List<Appointment> findByPatientId(Long patientId);

    // Check conflit: le docteur a déjà un RDV au même startAt ?
    boolean existsByDoctorIdAndStartAt(Long doctorId, LocalDateTime startAt);
}
