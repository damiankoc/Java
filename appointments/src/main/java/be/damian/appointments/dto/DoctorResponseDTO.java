package be.damian.appointments.dto;

import lombok.Data;

@Data
public class DoctorResponseDTO {
    private Long id;        // id DB
    private String name;    // nom du docteur
    private String specialty; // spécialité
}
