package be.damian.appointments.controller;

import be.damian.appointments.dto.AppointmentStatusUpdateDTO;
import be.damian.appointments.dto.AppointmentCreateRequestDTO;
import be.damian.appointments.dto.AppointmentResponseDTO;
import be.damian.appointments.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // POST /api/appointments -> crée un RDV
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentResponseDTO create(@Valid @RequestBody AppointmentCreateRequestDTO dto) {
        return appointmentService.create(dto);
    }

    // GET /api/appointments/by-doctor/{doctorId} -> RDV d'un docteur
    @GetMapping("/by-doctor/{doctorId}")
    public List<AppointmentResponseDTO> findByDoctor(@PathVariable Long doctorId) {
        return appointmentService.findByDoctorId(doctorId);
    }

    // GET /api/appointments/by-patient/{patientId} -> RDV d'un patient
    @GetMapping("/by-patient/{patientId}")
    public List<AppointmentResponseDTO> findByPatient(@PathVariable Long patientId) {
        return appointmentService.findByPatientId(patientId);
    }

    // PATCH /api/appointments/{id}/status -> update partiel: status
    @PatchMapping("/{id}/status")
    public AppointmentResponseDTO updateStatus(@PathVariable Long id,
                                              @Valid @RequestBody AppointmentStatusUpdateDTO dto) {
        // dto.getStatus() doit être non null (sinon 400 si validation bien faite)
        return appointmentService.updateStatus(id, dto.getStatus());
    }

    // GET /api/appointments/{id} -> récupérer un RDV par id
    @GetMapping("/{id}")
    public AppointmentResponseDTO findById(@PathVariable Long id) {
        return appointmentService.findById(id);
    }
}
