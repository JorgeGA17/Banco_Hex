package banco_hex.banco_hex.infraestructure.mapper;

import banco_hex.banco_hex.domain.entity.Periodo;
import banco_hex.banco_hex.infraestructure.model.dto.PeriodoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PeriodoResponseDTO;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class PeriodoMapper {

    private final ModelMapper modelMapper;

    public Periodo convertToEntity(PeriodoRequestDTO periodoRequestDTO) {
        return modelMapper.map(periodoRequestDTO, Periodo.class);
    }

    public PeriodoResponseDTO convertToDTO(Periodo periodo) {
        return modelMapper.map(periodo, PeriodoResponseDTO.class);
    }

    public List<PeriodoResponseDTO> convertToDTO(List<Periodo> periodos) {

        return periodos.stream()
                .map(this::convertToDTO)
                .toList();
    }

}
