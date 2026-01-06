package be.damian.appointments;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // point d'entrée + auto-config + scan des composants
public class AppointmentsApplication {

    public static void main(String[] args) {
        // Démarre tout le contexte Spring Boot
        SpringApplication.run(AppointmentsApplication.class, args);
    }
}
