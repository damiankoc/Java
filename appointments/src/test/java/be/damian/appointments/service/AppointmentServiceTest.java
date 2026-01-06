package be.damian.appointments.service;

import be.damian.appointments.common.exception.ConflictException;
import be.damian.appointments.dao.AppointmentDAO;
import be.damian.appointments.dao.DoctorDAO;
import be.damian.appointments.dao.PatientDAO;
import be.damian.appointments.dto.AppointmentCreateRequestDTO;
import be.damian.appointments.dto.AppointmentResponseDTO;
import be.damian.appointments.entity.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {

    @Mock
    private AppointmentDAO appointmentDAO;

    @Mock
    private PatientDAO patientDAO;

    @Mock
    private DoctorDAO doctorDAO;

    @InjectMocks
    private AppointmentService appointmentService;

    @Test
    void createAppointment_shouldCreateSuccessfully() {

        // GIVEN
        AppointmentCreateRequestDTO dto = new AppointmentCreateRequestDTO();
        dto.setPatientId(1L);
        dto.setDoctorId(2L);
        dto.setStartAt(LocalDateTime.now().plusDays(1));

        Patient patient = new Patient();
        patient.setId(1L);

        Doctor doctor = new Doctor();
        doctor.setId(2L);

        when(patientDAO.findById(1L)).thenReturn(Optional.of(patient));
        when(doctorDAO.findById(2L)).thenReturn(Optional.of(doctor));
        when(appointmentDAO.existsByDoctorIdAndStartAt(2L, dto.getStartAt()))
                .thenReturn(false);

        Appointment saved = new Appointment();
        saved.setId(10L);
        saved.setPatient(patient);
        saved.setDoctor(doctor);
        saved.setStartAt(dto.getStartAt());
        saved.setStatus(AppointmentStatus.PLANNED);

        when(appointmentDAO.save(any(Appointment.class))).thenReturn(saved);

        // WHEN
        AppointmentResponseDTO result = appointmentService.create(dto);

        // THEN
        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals(AppointmentStatus.PLANNED, result.getStatus());
        assertEquals(1L, result.getPatientId());
        assertEquals(2L, result.getDoctorId());

        verify(appointmentDAO, times(1)).save(any(Appointment.class));
    }

    @Test
    void createAppointment_shouldThrowConflictException_ifDoctorAlreadyBooked() {

        // GIVEN
        AppointmentCreateRequestDTO dto = new AppointmentCreateRequestDTO();
        dto.setPatientId(1L);
        dto.setDoctorId(2L);
        dto.setStartAt(LocalDateTime.now().plusDays(1));

        Patient patient = new Patient();
        patient.setId(1L);

        Doctor doctor = new Doctor();
        doctor.setId(2L); // <-- IMPORTANT : sinon doctor.getId() = null

        when(patientDAO.findById(1L)).thenReturn(Optional.of(patient));
        when(doctorDAO.findById(2L)).thenReturn(Optional.of(doctor));

        when(appointmentDAO.existsByDoctorIdAndStartAt(2L, dto.getStartAt()))
                .thenReturn(true);

        // THEN
        assertThrows(ConflictException.class, () -> appointmentService.create(dto));

        // Et on vérifie qu'on n'a pas essayé de sauver un RDV
        verify(appointmentDAO, never()).save(any());
    }

}
