package be.damian.appointments.dao;

import be.damian.appointments.entity.Appointment;
import be.damian.appointments.repository.AppointmentRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class AppointmentDAO {

    private final AppointmentRepository appointmentRepository;

    public AppointmentDAO(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public Appointment save(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public Optional<Appointment> findById(Long id) {
        return appointmentRepository.findById(id);
    }

    public List<Appointment> findAll() {
        return appointmentRepository.findAll();
    }

    public void deleteById(Long id) {
        appointmentRepository.deleteById(id);
    }

    // RDV d'un docteur
    public List<Appointment> findByDoctorId(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }

    // RDV d'un patient
    public List<Appointment> findByPatientId(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    // Check conflit de planning pour un docteur à une date/heure exacte
    public boolean existsByDoctorIdAndStartAt(Long doctorId, LocalDateTime startAt) {
        return appointmentRepository.existsByDoctorIdAndStartAt(doctorId, startAt);
    }
}
