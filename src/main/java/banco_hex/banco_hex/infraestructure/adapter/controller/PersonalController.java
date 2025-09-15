package banco_hex.banco_hex.infraestructure.adapter.controller;

import banco_hex.banco_hex.aplication.service.PersonalService;
import banco_hex.banco_hex.infraestructure.model.dto.PersonalRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PersonalResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Personas")
@AllArgsConstructor
@CrossOrigin(originPatterns = "http://localhost:4200/")

public class PersonalController {

    private final PersonalService personalServicePort;

    @GetMapping
    public ResponseEntity<List<PersonalResponseDTO>> getAllPersonas() {
        List<PersonalResponseDTO> personas = personalServicePort.getAllPersonas();
        return new ResponseEntity<>(personas, HttpStatus.OK);
    }

    @GetMapping("/{personalPk}")
    public ResponseEntity<PersonalResponseDTO> getPersonalById(@PathVariable Long personalPk) {
        PersonalResponseDTO personal = personalServicePort.getPersonalById(personalPk);
        return new ResponseEntity<>(personal, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<PersonalResponseDTO> createPersonal(@Validated @RequestBody PersonalRequestDTO personalDTO) {
        PersonalResponseDTO createdPersonal = personalServicePort.createPersonal(personalDTO);
        return new ResponseEntity<>(createdPersonal, HttpStatus.CREATED);
    }

    @PutMapping("/{personalPk}")
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<PersonalResponseDTO> updatePersonal(@PathVariable Long personalPk, @Valid @RequestBody PersonalRequestDTO personalDTO) {
        PersonalResponseDTO updatedPersonal = personalServicePort.updatePersonal(personalPk, personalDTO);
        return new ResponseEntity<>(updatedPersonal, HttpStatus.OK);
    }

    @DeleteMapping("/{personalPk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePersonal(@PathVariable Long personalPk) {
        personalServicePort.deletePersonal(personalPk);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}