package be.damian.appointments.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AppointmentCreateRequestDTO {

    @NotNull // obligatoire
    private Long patientId;

    @NotNull
    private Long doctorId;

    @NotNull
    @Future // date doit être dans le futur
    private LocalDateTime startAt;
}
