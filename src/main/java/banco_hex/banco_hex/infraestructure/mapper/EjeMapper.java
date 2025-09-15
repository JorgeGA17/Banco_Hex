package banco_hex.banco_hex.infraestructure.mapper;


import banco_hex.banco_hex.domain.entity.Eje;
import banco_hex.banco_hex.infraestructure.model.dto.EjeRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EjeResponseDTO;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class EjeMapper {

    private final ModelMapper modelMapper;

    @PostConstruct
    public void init() {

    }

    public Eje convertToEntity(EjeRequestDTO ejeRequestDTO) {
        return modelMapper.map(ejeRequestDTO, Eje.class);
    }

    public EjeResponseDTO convertToDTO(Eje eje) {
        return modelMapper.map(eje, EjeResponseDTO.class);
    }

    public List<EjeResponseDTO> convertToDTO(List<Eje> ejes) {

        return ejes.stream()
                .map(this::convertToDTO)
                .toList();
    }
}