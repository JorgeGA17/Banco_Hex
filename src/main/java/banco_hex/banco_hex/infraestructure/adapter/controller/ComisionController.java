package banco_hex.banco_hex.infraestructure.adapter.controller;


import banco_hex.banco_hex.aplication.service.ComisionService;
import banco_hex.banco_hex.domain.port.input.ComisionServicePort;
import banco_hex.banco_hex.infraestructure.model.dto.ComisionRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.ComisionResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Comisiones")
@AllArgsConstructor
@CrossOrigin(originPatterns = "http://localhost:4200/")


public class ComisionController {

    private final ComisionServicePort comisionServicePort;

    @GetMapping
    public ResponseEntity<List<ComisionResponseDTO>> getAllComisiones() {
        List<ComisionResponseDTO> comisiones = comisionServicePort.getAllComisiones();
        return new ResponseEntity<>(comisiones, HttpStatus.OK);
    }

    @GetMapping("/{comisionPk}")
    public ResponseEntity<ComisionResponseDTO> getComisionById(@PathVariable Long comisionPk) {
        ComisionResponseDTO comision = comisionServicePort.getComisionById(comisionPk);
        return new ResponseEntity<>(comision, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<ComisionResponseDTO> createComision(@Validated @RequestBody ComisionRequestDTO comisionDTO) {
        ComisionResponseDTO createdComision = comisionServicePort.createComision(comisionDTO);
        return new ResponseEntity<>(createdComision, HttpStatus.CREATED);
    }

    @PutMapping("/{comisionPk}")
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<ComisionResponseDTO> updateComision(@PathVariable Long comisionPk, @Valid @RequestBody ComisionRequestDTO comisionDTO) {
        ComisionResponseDTO updatedComision =comisionServicePort.updateComision(comisionPk, comisionDTO);
        return new ResponseEntity<>(updatedComision, HttpStatus.OK);
    }

    @DeleteMapping("/{comisionPk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteComision(@PathVariable Long comisionPk) {
        comisionServicePort.deleteComision(comisionPk);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
