package be.damian.appointments.dto;

import be.damian.appointments.entity.AppointmentStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AppointmentResponseDTO {

    private Long id;                 // id du RDV
    private LocalDateTime startAt;   // date/heure du RDV
    private AppointmentStatus status; // PLANNED / DONE / CANCELLED etc.
    private Long patientId;          // FK patient
    private Long doctorId;           // FK doctor
}
