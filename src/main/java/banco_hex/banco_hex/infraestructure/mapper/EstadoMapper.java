package banco_hex.banco_hex.infraestructure.mapper;

import banco_hex.banco_hex.domain.entity.Estado;
import banco_hex.banco_hex.infraestructure.model.dto.EstadoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EstadoResponseDTO;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component

public class EstadoMapper {

    private final ModelMapper modelMapper;

    public Estado convertToEntity(EstadoRequestDTO estadoRequestDTO) {
        return modelMapper.map(estadoRequestDTO, Estado.class);
    }

    public EstadoResponseDTO convertToDTO(Estado estado) {
        return modelMapper.map(estado, EstadoResponseDTO.class);
    }

    public List<EstadoResponseDTO> convertToDTO(List<Estado> estados) {

        return estados.stream()
                .map(this::convertToDTO)
                .toList();
    }

}
