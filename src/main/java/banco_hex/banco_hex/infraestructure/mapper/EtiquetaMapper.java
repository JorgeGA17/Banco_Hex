package banco_hex.banco_hex.infraestructure.mapper;


import banco_hex.banco_hex.domain.entity.Etiqueta;
import banco_hex.banco_hex.infraestructure.model.dto.EtiquetaRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EtiquetaResponseDTO;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component

public class EtiquetaMapper {

    private final ModelMapper modelMapper;

    @PostConstruct
    public void init() {

    }

    public Etiqueta convertToEntity(EtiquetaRequestDTO etiquetaRequestDTO) {
        return modelMapper.map(etiquetaRequestDTO, Etiqueta.class);
    }

    public EtiquetaResponseDTO convertToDTO(Etiqueta etiqueta) {
        return modelMapper.map(etiqueta, EtiquetaResponseDTO.class);
    }

    public List<EtiquetaResponseDTO> convertToDTO(List<Etiqueta> etiquetas) {
        return etiquetas.stream()
                .map(this::convertToDTO)
                .toList();
    }


}
