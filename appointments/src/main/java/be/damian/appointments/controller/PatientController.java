package be.damian.appointments.controller;

import be.damian.appointments.dto.PatientRequestDTO;
import be.damian.appointments.dto.PatientResponseDTO;
import be.damian.appointments.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // POST /api/patients -> création patient
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PatientResponseDTO create(@Valid @RequestBody PatientRequestDTO dto) {
        return patientService.create(dto);
    }

    // GET /api/patients -> liste patients
    @GetMapping
    public List<PatientResponseDTO> findAll() {
        return patientService.findAll();
    }

    // GET /api/patients/{id} -> patient par id
    @GetMapping("/{id}")
    public PatientResponseDTO findById(@PathVariable Long id) {
        return patientService.findById(id);
    }

    // DELETE /api/patients/{id} -> suppression (204)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        patientService.delete(id);
    }

    // PUT /api/patients/{id} -> update complet
    @PutMapping("/{id}")
    public PatientResponseDTO update(@PathVariable Long id, @Valid @RequestBody PatientRequestDTO dto) {
        return patientService.update(id, dto);
    }
}
