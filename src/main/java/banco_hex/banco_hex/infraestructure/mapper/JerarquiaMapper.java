package banco_hex.banco_hex.infraestructure.mapper;

import banco_hex.banco_hex.domain.entity.Jerarquia;
import banco_hex.banco_hex.infraestructure.model.dto.JerarquiaRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.JerarquiaResponseDTO;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component

public class JerarquiaMapper {

    private final ModelMapper modelMapper;

    @PostConstruct
    public void init() {

    }

    public Jerarquia convertToEntity(JerarquiaRequestDTO jerarquiaRequestDTO) {
        return modelMapper.map(jerarquiaRequestDTO, Jerarquia.class);
    }

    public JerarquiaResponseDTO convertToDTO(Jerarquia jerarquia) {
        return modelMapper.map(jerarquia, JerarquiaResponseDTO.class);
    }

    public List<JerarquiaResponseDTO> convertToDTO(List<Jerarquia> jerarquias) {

        return jerarquias.stream()
                .map(this::convertToDTO)
                .toList();
    }


}
