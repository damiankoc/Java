package be.damian.appointments.controller;

import be.damian.appointments.dto.DoctorRequestDTO;
import be.damian.appointments.dto.DoctorResponseDTO;
import be.damian.appointments.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // API REST (retour JSON)
@RequestMapping("/api/doctors") // prefix: /api/doctors/...
public class DoctorController {

    private final DoctorService doctorService;

    // Injection par constructeur (bonne pratique)
    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // POST /api/doctors  -> crée un doctor
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 201
    public DoctorResponseDTO create(@Valid @RequestBody DoctorRequestDTO dto) {
        // @Valid déclenche les validations du DTO (NotBlank, etc.)
        return doctorService.create(dto);
    }

    // GET /api/doctors -> liste tous les doctors
    @GetMapping
    public List<DoctorResponseDTO> findAll() {
        return doctorService.findAll();
    }

    // GET /api/doctors/{id} -> récupère un doctor par id
    @GetMapping("/{id}")
    public DoctorResponseDTO findById(@PathVariable Long id) {
        return doctorService.findById(id); // 404 si absent (NotFoundException)
    }

    // DELETE /api/doctors/{id} -> supprime
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204 (pas de body)
    public void delete(@PathVariable Long id) {
        doctorService.delete(id); // idéalement: 404 si absent (géré côté service)
    }

    // PUT /api/doctors/{id} -> modifie complètement name/specialty
    @PutMapping("/{id}")
    public DoctorResponseDTO update(@PathVariable Long id, @Valid @RequestBody DoctorRequestDTO dto) {
        return doctorService.update(id, dto);
    }
}
