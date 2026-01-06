package be.damian.appointments.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor // JPA a besoin d'un constructeur sans args
@Entity // JPA: classe persistée
@Table(
    name = "patients",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_patients_email",
        columnNames = {"email"} // 1 email = 1 patient
    )
)
public class Patient {

    @Id // clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment côté PostgreSQL
    private Long id;

    @NotBlank // pas null, pas vide
    @Column(nullable = false) // DB: NOT NULL
    private String name;

    @NotBlank
    @Email // format email valide
    @Column(nullable = false, unique = true) // (bonus) unique côté schema
    private String email;
}
