package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.PresidenteRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PresidenteResponseDTO;

import java.util.List;

public interface PresidenteServicePort {
    List<PresidenteResponseDTO> getAllPresidentes();
    PresidenteResponseDTO getPresidenteById(Long presidentePk);
    PresidenteResponseDTO createPresidente(PresidenteRequestDTO presidenteRequestDTO);
    PresidenteResponseDTO updatePresidente(Long presidentePk, PresidenteRequestDTO presidenteRequestDTO);
    void deletePresidente(Long presidentePk);
}
