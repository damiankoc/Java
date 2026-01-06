package be.damian.appointments.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PatientRequestDTO {

    @NotBlank // pas null / pas vide
    private String name;

    @NotBlank
    @Email // format email valide
    private String email;
}
