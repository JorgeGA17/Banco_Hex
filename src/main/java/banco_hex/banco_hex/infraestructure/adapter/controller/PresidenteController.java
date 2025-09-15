package banco_hex.banco_hex.infraestructure.adapter.controller;

import banco_hex.banco_hex.aplication.service.PresidenteService;
import banco_hex.banco_hex.infraestructure.model.dto.PresidenteRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PresidenteResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Presidentes")
@AllArgsConstructor
@CrossOrigin(originPatterns = "http://localhost:4200/")

public class PresidenteController {
    private final PresidenteService presidenteServicePort;

    @GetMapping
    public ResponseEntity<List<PresidenteResponseDTO>> getAllPresidentes() {
        List<PresidenteResponseDTO> presidentes = presidenteServicePort.getAllPresidentes();
        return new ResponseEntity<>(presidentes, HttpStatus.OK);
    }

    @GetMapping("/{presidentePk}")
    public ResponseEntity<PresidenteResponseDTO> getPresidenteById(@PathVariable Long presidentePk) {
        PresidenteResponseDTO presidente = presidenteServicePort.getPresidenteById(presidentePk);
        return new ResponseEntity<>(presidente, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<PresidenteResponseDTO> createPresidente(@Validated @RequestBody PresidenteRequestDTO presidenteDTO) {
        PresidenteResponseDTO createdPresidente = presidenteServicePort.createPresidente(presidenteDTO);
        return new ResponseEntity<>(createdPresidente, HttpStatus.CREATED);
    }

    @PutMapping("/{presidentePk}")
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<PresidenteResponseDTO> updatePresidente(@PathVariable Long presidentePk, @Valid @RequestBody PresidenteRequestDTO presidenteDTO) {
        PresidenteResponseDTO updatedPresidente = presidenteServicePort.updatePresidente(presidentePk, presidenteDTO);
        return new ResponseEntity<>(updatedPresidente, HttpStatus.OK);
    }

    @DeleteMapping("/{presidentePk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePresidente(@PathVariable Long presidentePk) {
        presidenteServicePort.deletePresidente(presidentePk);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
