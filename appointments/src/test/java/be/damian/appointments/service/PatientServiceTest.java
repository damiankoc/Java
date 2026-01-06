package be.damian.appointments.service;

import be.damian.appointments.dao.PatientDAO;
import be.damian.appointments.dto.PatientRequestDTO;
import be.damian.appointments.dto.PatientResponseDTO;
import be.damian.appointments.entity.Patient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Active Mockito pour JUnit 5
class PatientServiceTest {

    @Mock
    private PatientDAO patientDAO; // DAO mocké (pas de DB)

    @InjectMocks
    private PatientService patientService; // Service testé

    @Test
    void createPatient_shouldReturnPatientResponseDTO() {

        // GIVEN
        PatientRequestDTO dto = new PatientRequestDTO();
        dto.setName("John");
        dto.setEmail("john@test.com");

        Patient savedPatient = new Patient();
        savedPatient.setId(1L);
        savedPatient.setName("John");
        savedPatient.setEmail("john@test.com");

        when(patientDAO.save(any(Patient.class))).thenReturn(savedPatient);

        // WHEN
        PatientResponseDTO result = patientService.create(dto);

        // THEN
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("John", result.getName());
        assertEquals("john@test.com", result.getEmail());

        verify(patientDAO, times(1)).save(any(Patient.class));
    }

    @Test
    void findById_shouldReturnPatient_whenExists() {

        // GIVEN
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setName("Alice");
        patient.setEmail("alice@test.com");

        when(patientDAO.findById(1L)).thenReturn(Optional.of(patient));

        // WHEN
        PatientResponseDTO result = patientService.findById(1L);

        // THEN
        assertEquals(1L, result.getId());
        assertEquals("Alice", result.getName());
        assertEquals("alice@test.com", result.getEmail());
    }
}
