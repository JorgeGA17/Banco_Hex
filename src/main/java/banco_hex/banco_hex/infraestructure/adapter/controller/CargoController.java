package banco_hex.banco_hex.infraestructure.adapter.controller;

import banco_hex.banco_hex.aplication.service.CargoService;
import banco_hex.banco_hex.domain.port.input.CargoServicePort;
import banco_hex.banco_hex.infraestructure.model.dto.CargoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.CargoResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Cargos")
@AllArgsConstructor
@CrossOrigin(originPatterns = "http://localhost:4200/")

public class CargoController {

    private final CargoServicePort cargoServicePort;

    @GetMapping
    public ResponseEntity<List<CargoResponseDTO>> getAllCargos() {
        List<CargoResponseDTO> cargos = cargoServicePort.getAllCargos();
        return new ResponseEntity<>(cargos, HttpStatus.OK);
    }

    @GetMapping("/{cargoPk}")
    public ResponseEntity<CargoResponseDTO> getCargoById(@PathVariable Long cargoPk) {
        CargoResponseDTO cargo = cargoServicePort.getCargoById(cargoPk);
        return new ResponseEntity<>(cargo, HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CargoResponseDTO> createCargo(@Validated @RequestBody CargoRequestDTO cargoDTO) {
        CargoResponseDTO createdCargo = cargoServicePort.createCargo(cargoDTO);
        return new ResponseEntity<>(createdCargo, HttpStatus.CREATED);
    }

    @PutMapping("/{cargoPk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CargoResponseDTO> updateCargo(@PathVariable Long cargoPk, @Valid @RequestBody CargoRequestDTO cargoDTO) {
        CargoResponseDTO updatedCargo = cargoServicePort.updateCargo(cargoPk, cargoDTO);
        return new ResponseEntity<>(updatedCargo, HttpStatus.OK);
    }

    @DeleteMapping("/{cargoPk}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCargo(@PathVariable Long cargoPk) {
        cargoServicePort.deleteCargo(cargoPk);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
