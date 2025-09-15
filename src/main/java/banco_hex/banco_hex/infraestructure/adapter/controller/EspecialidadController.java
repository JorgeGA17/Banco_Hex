package banco_hex.banco_hex.infraestructure.adapter.controller;


import banco_hex.banco_hex.aplication.service.EspecialidadService;
import banco_hex.banco_hex.infraestructure.model.dto.EspecialidadRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EspecialidadResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/Especialidades")
@AllArgsConstructor
@CrossOrigin(originPatterns = "http://localhost:4200/")

public class EspecialidadController {

    private final EspecialidadService especialidadServicePort;

    @GetMapping
    public ResponseEntity<List<EspecialidadResponseDTO>> getAllEspecialidades() {
        List<EspecialidadResponseDTO> especialidades = especialidadServicePort.getAllEspecialidades();
        return new ResponseEntity<>(especialidades, HttpStatus.OK);
    }

    @GetMapping("/{especialidadPk}")
    public ResponseEntity<EspecialidadResponseDTO> getEspecialidadById(@PathVariable Long especialidadPk) {
        EspecialidadResponseDTO especialidad= especialidadServicePort.getEspecialidadById(especialidadPk);
        return new ResponseEntity<>(especialidad, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EspecialidadResponseDTO> createEspecialidad(@Validated @RequestBody EspecialidadRequestDTO especialidadDTO) {
        EspecialidadResponseDTO createdEspecialidad = especialidadServicePort.createEspecialidad(especialidadDTO);
        return new ResponseEntity<>(createdEspecialidad, HttpStatus.CREATED);
    }

    @PutMapping("/{especialidadPk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EspecialidadResponseDTO> updateEspecialidad(@PathVariable Long especialidadPk, @Valid @RequestBody EspecialidadRequestDTO especialidadDTO) {
        EspecialidadResponseDTO uptdateEspecialidad = especialidadServicePort.updateEspecialidad(especialidadPk,especialidadDTO);
        return new ResponseEntity<>(uptdateEspecialidad, HttpStatus.OK);
    }

    @DeleteMapping("/{especialidadPk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEspecialidad(@PathVariable Long especialidadPk) {
        especialidadServicePort.deleteEspecialidad(especialidadPk);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}

