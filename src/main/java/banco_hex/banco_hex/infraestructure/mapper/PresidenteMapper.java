package banco_hex.banco_hex.infraestructure.mapper;

import banco_hex.banco_hex.domain.entity.Presidente;
import banco_hex.banco_hex.infraestructure.model.dto.PresidenteRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PresidenteResponseDTO;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class PresidenteMapper {
    private final ModelMapper modelMapper;

    public Presidente convertToEntity(PresidenteRequestDTO presidenteRequestDTO) {
        return modelMapper.map(presidenteRequestDTO, Presidente.class);
    }

    public PresidenteResponseDTO convertToDTO(Presidente presidente) {
        PresidenteResponseDTO presidenteResponseDTO = modelMapper.map(presidente, PresidenteResponseDTO.class);

        if (presidente.getPeriodofk() != null) {
            presidenteResponseDTO.setPeriodoId(presidente.getPeriodofk().getPeriodoPk());
            presidenteResponseDTO.setPeriodoNombre(presidente.getPeriodofk().getXnombre());
        } else {
            presidenteResponseDTO.setPeriodoId(null);
            presidenteResponseDTO.setPeriodoNombre(null);
        }

        if (presidente.getCortefk() != null) {
            presidenteResponseDTO.setCorteId(presidente.getCortefk().getCortePk());
            presidenteResponseDTO.setCorteNombre(presidente.getCortefk().getXnombreCorto());
        } else {
            presidenteResponseDTO.setCorteId(null);
            presidenteResponseDTO.setCorteNombre(null);
        }

        if (presidente.getPersonalfk() != null) {
           presidenteResponseDTO.setPersonalId(presidente.getPersonalfk().getPersonalPk());
            presidenteResponseDTO.setPersonalNombre(presidente.getPersonalfk().getXnombreCompleto());
        } else {
            presidenteResponseDTO.setPersonalId(null);
            presidenteResponseDTO.setPersonalNombre(null);
        }

        return presidenteResponseDTO;

    }

    public List<PresidenteResponseDTO> convertToDTO(List<Presidente> presidentes) {

        return presidentes.stream()
                .map(this::convertToDTO)
                .toList();
    }

}
