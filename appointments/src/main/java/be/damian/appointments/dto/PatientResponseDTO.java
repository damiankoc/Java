package be.damian.appointments.dto;

import lombok.Data;

@Data
public class PatientResponseDTO {
    private Long id;
    private String name;
    private String email;
}
