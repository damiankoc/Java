package be.damian.appointments.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data // Lombok: getters/setters/toString/equals/hashCode
public class DoctorRequestDTO {

    @NotBlank // validation: pas vide
    private String name;

    @NotBlank
    private String specialty;
}
