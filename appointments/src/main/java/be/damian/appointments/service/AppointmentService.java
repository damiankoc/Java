package be.damian.appointments.service;

import be.damian.appointments.common.exception.ConflictException;
import be.damian.appointments.common.exception.NotFoundException;
import be.damian.appointments.dao.AppointmentDAO;
import be.damian.appointments.dao.DoctorDAO;
import be.damian.appointments.dao.PatientDAO;
import be.damian.appointments.dto.AppointmentCreateRequestDTO;
import be.damian.appointments.dto.AppointmentResponseDTO;
import be.damian.appointments.entity.Appointment;
import be.damian.appointments.entity.AppointmentStatus;
import be.damian.appointments.entity.Doctor;
import be.damian.appointments.entity.Patient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentDAO appointmentDAO;
    private final PatientDAO patientDAO;
    private final DoctorDAO doctorDAO;

    public AppointmentService(AppointmentDAO appointmentDAO, PatientDAO patientDAO, DoctorDAO doctorDAO) {
        this.appointmentDAO = appointmentDAO;
        this.patientDAO = patientDAO;
        this.doctorDAO = doctorDAO;
    }

    // Create RDV avec checks métier
    public AppointmentResponseDTO create(AppointmentCreateRequestDTO dto) {

        // 1) patient doit exister
        Patient patient = patientDAO.findById(dto.getPatientId())
                .orElseThrow(() -> new NotFoundException("Patient not found"));

        // 2) doctor doit exister
        Doctor doctor = doctorDAO.findById(dto.getDoctorId())
                .orElseThrow(() -> new NotFoundException("Doctor not found"));

        // 3) check conflit planning (même doctor + même startAt)
        boolean conflict = appointmentDAO.existsByDoctorIdAndStartAt(doctor.getId(), dto.getStartAt());
        if (conflict) {
            throw new ConflictException("Doctor already has an appointment at this time");
        }

        // 4) construire l'entity
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStartAt(dto.getStartAt());
        appointment.setStatus(AppointmentStatus.PLANNED); // status initial

        // 5) persist
        Appointment saved = appointmentDAO.save(appointment);
        return toResponseDTO(saved);
    }

    // Mapper entity -> DTO (on renvoie ids patient/doctor, pas les objets complets)
    private AppointmentResponseDTO toResponseDTO(Appointment a) {
        AppointmentResponseDTO dto = new AppointmentResponseDTO();
        dto.setId(a.getId());
        dto.setStartAt(a.getStartAt());
        dto.setStatus(a.getStatus());
        dto.setPatientId(a.getPatient().getId());
        dto.setDoctorId(a.getDoctor().getId());
        return dto;
    }

    public List<AppointmentResponseDTO> findByDoctorId(Long doctorId) {
        // 404 si le doctor n'existe pas
        doctorDAO.findById(doctorId).orElseThrow(() -> new NotFoundException("Doctor not found"));

        return appointmentDAO.findByDoctorId(doctorId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public List<AppointmentResponseDTO> findByPatientId(Long patientId) {
        // 404 si le patient n'existe pas
        patientDAO.findById(patientId).orElseThrow(() -> new NotFoundException("Patient not found"));

        return appointmentDAO.findByPatientId(patientId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public AppointmentResponseDTO updateStatus(Long appointmentId, AppointmentStatus newStatus) {
        // Guard simple (au cas où le Controller n'a pas validé)
        if (newStatus == null) {
            throw new ConflictException("New status cannot be null"); // ou IllegalArgumentException + 400
        }

        Appointment appointment = appointmentDAO.findById(appointmentId)
                .orElseThrow(() -> new NotFoundException("Appointment not found"));

        appointment.setStatus(newStatus);
        Appointment saved = appointmentDAO.save(appointment);
        return toResponseDTO(saved);
    }

    public AppointmentResponseDTO findById(Long id) {
        Appointment appointment = appointmentDAO.findById(id)
                .orElseThrow(() -> new NotFoundException("Appointment not found"));
        return toResponseDTO(appointment);
    }
}
