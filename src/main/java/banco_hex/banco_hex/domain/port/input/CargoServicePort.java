package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.CargoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.CargoResponseDTO;

import java.util.List;

public interface CargoServicePort {
    List<CargoResponseDTO> getAllCargos();
    CargoResponseDTO getCargoById(Long cargoPk);
    CargoResponseDTO createCargo(CargoRequestDTO cargoRequestDTO);
    CargoResponseDTO updateCargo(Long cargoPk, CargoRequestDTO cargoRequestDTO);
    void deleteCargo(Long cargoPk);
}
