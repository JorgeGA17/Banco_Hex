package banco_hex.banco_hex.infraestructure.adapter.controller;

import banco_hex.banco_hex.aplication.service.ProyectoService;
import banco_hex.banco_hex.infraestructure.model.dto.ProyectoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.ProyectoResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Proyectos")
@AllArgsConstructor
@CrossOrigin(originPatterns = "http://localhost:4200/")

public class ProyectoController {

    private final ProyectoService proyectoServicePort;


    @GetMapping
    public ResponseEntity<List<ProyectoResponseDTO>> getAllProyectos() {
        List<ProyectoResponseDTO> proyectos = proyectoServicePort.getAllProyectos();
        return new ResponseEntity<>(proyectos, HttpStatus.OK);
     }


    @GetMapping("/{proyectopk}")
    public ResponseEntity<ProyectoResponseDTO> getProyectoById(@PathVariable Long proyectopk) {
        ProyectoResponseDTO proyecto= proyectoServicePort.getProyectoById(proyectopk);
        return new ResponseEntity<>(proyecto, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<ProyectoResponseDTO> createProyecto(@Validated @RequestBody ProyectoRequestDTO proyectoDTO) {
        ProyectoResponseDTO createdProyecto = proyectoServicePort.createProyecto(proyectoDTO);
        return new ResponseEntity<>(createdProyecto, HttpStatus.CREATED);
    }

    @PutMapping("/{proyectopk}")
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<ProyectoResponseDTO> updateProyecto(@PathVariable Long proyectopk, @Valid @RequestBody ProyectoRequestDTO proyectoDTO) {
        ProyectoResponseDTO uptdateProyecto = proyectoServicePort.updateProyecto(proyectopk,proyectoDTO);
        return new ResponseEntity<>(uptdateProyecto, HttpStatus.OK);
    }

    @DeleteMapping("/{proyectopk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteProyecto(@PathVariable Long proyectopk) {
        proyectoServicePort.deleteProyecto(proyectopk);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
