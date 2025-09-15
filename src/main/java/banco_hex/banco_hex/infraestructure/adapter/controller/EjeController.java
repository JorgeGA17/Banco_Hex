package banco_hex.banco_hex.infraestructure.adapter.controller;

import banco_hex.banco_hex.aplication.service.EjeService;
import banco_hex.banco_hex.domain.port.input.EjeServicePort;
import banco_hex.banco_hex.infraestructure.model.dto.EjeRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EjeResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Ejes")
@AllArgsConstructor
@CrossOrigin(originPatterns = "http://localhost:4200/")

public class EjeController {
    private final EjeServicePort ejeServicePort;

    @GetMapping
    public ResponseEntity<List<EjeResponseDTO>> getAllEjes() {
        List<EjeResponseDTO> ejes = ejeServicePort.getAllEjes();
        return new ResponseEntity<>(ejes, HttpStatus.OK);
    }

    @GetMapping("/{ejePk}")
    public ResponseEntity<EjeResponseDTO> getEjeById(@PathVariable Long ejePk) {
        EjeResponseDTO eje = ejeServicePort.getEjeById(ejePk);
        return new ResponseEntity<>(eje, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EjeResponseDTO> createEje(@Validated @RequestBody EjeRequestDTO ejeDTO) {
        EjeResponseDTO createdEje = ejeServicePort.createEje(ejeDTO);
        return new ResponseEntity<>(createdEje, HttpStatus.CREATED);
    }

    @PutMapping("/{ejePk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EjeResponseDTO> updateEje(@PathVariable Long ejePk, @Valid @RequestBody EjeRequestDTO ejeDTO) {
        EjeResponseDTO updatedEje = ejeServicePort.updateEje(ejePk, ejeDTO);
        return new ResponseEntity<>(updatedEje, HttpStatus.OK);
    }

    @DeleteMapping("/{ejePk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEje(@PathVariable Long ejePk) {
        ejeServicePort.deleteEje(ejePk);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
