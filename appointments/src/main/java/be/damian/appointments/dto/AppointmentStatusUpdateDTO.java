package be.damian.appointments.dto;

import be.damian.appointments.entity.AppointmentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AppointmentStatusUpdateDTO {

    @NotNull // obligatoire
    private AppointmentStatus status;
}
