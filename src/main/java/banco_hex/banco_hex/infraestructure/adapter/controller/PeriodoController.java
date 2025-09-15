package banco_hex.banco_hex.infraestructure.adapter.controller;

import banco_hex.banco_hex.aplication.service.PeriodoService;
import banco_hex.banco_hex.infraestructure.model.dto.PeriodoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PeriodoResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Periodos")
@AllArgsConstructor
@CrossOrigin(originPatterns = "http://localhost:4200/")

public class PeriodoController {

    private final PeriodoService periodoServicePort;

    @GetMapping
    public ResponseEntity<List<PeriodoResponseDTO>> getAllPeriodos() {
        List<PeriodoResponseDTO> periodos = periodoServicePort.getAllPeriodos();
        return new ResponseEntity<>(periodos, HttpStatus.OK);
    }

    @GetMapping("/{periodoPk}")
    public ResponseEntity<PeriodoResponseDTO> getPeriodoById(@PathVariable Long periodoPk) {
        PeriodoResponseDTO periodo = periodoServicePort.getPeriodoById(periodoPk);
        return new ResponseEntity<>(periodo, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<PeriodoResponseDTO> createPeriodo(@Validated @RequestBody PeriodoRequestDTO periodoDTO) {
        PeriodoResponseDTO createdPeriodo = periodoServicePort.createPeriodo(periodoDTO);
        return new ResponseEntity<>(createdPeriodo, HttpStatus.CREATED);
    }

    @PutMapping("/{periodoPk}")
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<PeriodoResponseDTO> updatePeriodo(@PathVariable Long periodoPk, @Valid @RequestBody PeriodoRequestDTO periodoDTO) {
        PeriodoResponseDTO updatedPeriodo = periodoServicePort.updatePeriodo(periodoPk, periodoDTO);
        return new ResponseEntity<>(updatedPeriodo, HttpStatus.OK);
    }

    @DeleteMapping("/{periodoPk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePeriodo(@PathVariable Long periodoPk) {
        periodoServicePort.deletePeriodo(periodoPk);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
