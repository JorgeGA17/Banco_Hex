package banco_hex.banco_hex.infraestructure.adapter.controller;

import banco_hex.banco_hex.aplication.service.EstadoService;
import banco_hex.banco_hex.infraestructure.model.dto.EstadoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EstadoResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Estados")
@AllArgsConstructor
@CrossOrigin(originPatterns = "http://localhost:4200/")

public class EstadoController {
    private final EstadoService estadoServicePort;

    @GetMapping
    public ResponseEntity<List<EstadoResponseDTO>> getAllEstados() {
        List<EstadoResponseDTO> estados = estadoServicePort.getAllEstados();
        return new ResponseEntity<>(estados, HttpStatus.OK);
    }

    @GetMapping("/{estadoPk}")
    public ResponseEntity<EstadoResponseDTO> getEstadoById(@PathVariable Long estadoPk) {
        EstadoResponseDTO estado= estadoServicePort.getEstadoById(estadoPk);
        return new ResponseEntity<>(estado, HttpStatus.OK);

    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EstadoResponseDTO> createEstado(@Validated @RequestBody EstadoRequestDTO estadoDTO) {
        EstadoResponseDTO createdEstado = estadoServicePort.createEstado(estadoDTO);
        return new ResponseEntity<>(createdEstado, HttpStatus.CREATED);
    }

    @PutMapping("/{estadoPk}")
    @PreAuthorize("hasAnyRole('ADMIN','SECRETARIO')")
    public ResponseEntity<EstadoResponseDTO> updateEstado(@PathVariable Long estadoPk, @Valid @RequestBody EstadoRequestDTO estadoDTO) {
        EstadoResponseDTO uptdateEstado = estadoServicePort.updateEstado(estadoPk,estadoDTO);
        return new ResponseEntity<>(uptdateEstado, HttpStatus.OK);
    }

    @DeleteMapping("/{estadoPk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEstado(@PathVariable Long estadoPk) {
        estadoServicePort.deleteEstado(estadoPk);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
