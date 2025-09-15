package banco_hex.banco_hex.infraestructure.mapper;

import banco_hex.banco_hex.domain.entity.Cargo;
import banco_hex.banco_hex.infraestructure.model.dto.CargoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.CargoResponseDTO;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class CargoMapper {

    private final ModelMapper modelMapper;

    public Cargo convertToEntity(CargoRequestDTO cargoRequestDTO) {
        return modelMapper.map(cargoRequestDTO, Cargo.class);
    }

    public CargoResponseDTO convertToDTO(Cargo cargo) {
        return modelMapper.map(cargo, CargoResponseDTO.class);
    }

    public List<CargoResponseDTO> convertToDTO(List<Cargo> cargos) {
        return cargos.stream()
                .map(this::convertToDTO)
                .toList();
    }
}
