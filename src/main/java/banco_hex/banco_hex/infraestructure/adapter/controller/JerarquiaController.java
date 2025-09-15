package banco_hex.banco_hex.infraestructure.adapter.controller;

import banco_hex.banco_hex.aplication.service.JerarquiaService;
import banco_hex.banco_hex.infraestructure.model.dto.JerarquiaRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.JerarquiaResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Jerarquias")
@AllArgsConstructor
@CrossOrigin(originPatterns = "http://localhost:4200/")


public class JerarquiaController {

    private final JerarquiaService jerarquiaServicePort;

    @GetMapping
    public ResponseEntity<List<JerarquiaResponseDTO>> getAllJerarquias() {
        List<JerarquiaResponseDTO> jerarquias = jerarquiaServicePort.getAllJerarquias();
        return new ResponseEntity<>(jerarquias, HttpStatus.OK);
    }

    @GetMapping("/{jerarquiaPk}")
    public ResponseEntity<JerarquiaResponseDTO> getJerarquiaById(@PathVariable Long jerarquiaPk) {
        JerarquiaResponseDTO jerarquia= jerarquiaServicePort.getJerarquiaById(jerarquiaPk);
        return new ResponseEntity<>(jerarquia, HttpStatus.OK);

    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
     public ResponseEntity<JerarquiaResponseDTO> createJerarquia(@Validated @RequestBody JerarquiaRequestDTO jerarquiaDTO) {
        JerarquiaResponseDTO createdJerarquia = jerarquiaServicePort.createJerarquia(jerarquiaDTO);
        return new ResponseEntity<>(createdJerarquia, HttpStatus.CREATED);
    }

    @PutMapping("/{jerarquiaPk}")
    @PreAuthorize("hasRole('ADMIN')")
       public ResponseEntity<JerarquiaResponseDTO> updateJerarquia(@PathVariable Long jerarquiaPk, @Valid @RequestBody JerarquiaRequestDTO jerarquiaDTO) {
        JerarquiaResponseDTO uptdateJerarquia = jerarquiaServicePort.updateJerarquia(jerarquiaPk,jerarquiaDTO);
        return new ResponseEntity<>(uptdateJerarquia, HttpStatus.OK);
    }

    @DeleteMapping("/{jerarquiaPk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteJerarquia(@PathVariable Long jerarquiaPk) {
        jerarquiaServicePort.deleteJerarquia(jerarquiaPk);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
