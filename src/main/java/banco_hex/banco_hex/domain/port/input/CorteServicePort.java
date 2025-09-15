package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.CorteRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.CorteResponseDTO;

import java.util.List;

public interface CorteServicePort {

    List<CorteResponseDTO> getAllCortes();
    CorteResponseDTO getCorteById(Long cortePk);
    CorteResponseDTO createCorte (CorteRequestDTO corteRequestDTO);
    CorteResponseDTO updateCorte(Long cortePk, CorteRequestDTO corteRequestDTO);
    void deleteCorte(Long cortePk);
}
