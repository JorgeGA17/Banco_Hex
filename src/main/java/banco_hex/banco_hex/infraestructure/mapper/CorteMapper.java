package banco_hex.banco_hex.infraestructure.mapper;

import banco_hex.banco_hex.domain.entity.Corte;
import banco_hex.banco_hex.infraestructure.model.dto.CorteRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.CorteResponseDTO;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component

public class CorteMapper {

    private final ModelMapper modelMapper;

    public Corte convertToEntity(CorteRequestDTO corteRequestDTO) {
        return modelMapper.map(corteRequestDTO, Corte.class);
    }

    public CorteResponseDTO convertToDTO(Corte corte) {
        return modelMapper.map(corte, CorteResponseDTO.class);
    }

    public List<CorteResponseDTO> convertToDTO(List<Corte> cortes) {

        return cortes.stream()
                .map(this::convertToDTO)
                .toList();
    }

}


