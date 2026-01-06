package be.damian.appointments.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "doctors") // table doctors
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id géré par la DB (auto-increment)
    private Long id;

    @NotBlank // validation: pas null / pas vide / pas juste des espaces
    @Size(max = 100) // (optionnel) évite des noms énormes
    @Column(nullable = false) // contrainte DB: interdit null
    private String name;

    @NotBlank
    @Size(max = 100) // (optionnel)
    @Column(nullable = false)
    private String specialty;
}
