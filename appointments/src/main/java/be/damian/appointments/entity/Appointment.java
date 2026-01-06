package be.damian.appointments.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"patient", "doctor"}) // évite de "toucher" aux relations LAZY dans toString()
@Entity
@Table(
    name = "appointments",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_appointments_doctor_startat",
        columnNames = {"doctor_id", "start_at"} // 1 docteur ne peut pas avoir 2 RDV au même moment
    )
)
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID géré par la DB (auto-increment)
    private Long id;

    @NotNull
    @Future // validation : date du RDV doit être dans le futur
    @Column(name = "start_at", nullable = false) // colonne start_at obligatoire
    private LocalDateTime startAt;

    @NotNull
    @Enumerated(EnumType.STRING) // stocke "PLANNED" au lieu de 0/1/2
    @Column(nullable = false)
    private AppointmentStatus status;

    // ----- Relations -----

    @NotNull
    @ManyToOne(optional = false, fetch = FetchType.LAZY) // Many RDV -> 1 Patient
    @JoinColumn(name = "patient_id", nullable = false)   // FK patient_id obligatoire
    private Patient patient;

    @NotNull
    @ManyToOne(optional = false, fetch = FetchType.LAZY) // Many RDV -> 1 Doctor
    @JoinColumn(name = "doctor_id", nullable = false)    // FK doctor_id obligatoire
    private Doctor doctor;
}
