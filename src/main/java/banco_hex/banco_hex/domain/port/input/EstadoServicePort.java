package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.EstadoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EstadoResponseDTO;

import java.util.List;

public interface EstadoServicePort {
    List<EstadoResponseDTO> getAllEstados();
    EstadoResponseDTO getEstadoById(Long estadoPk);
    EstadoResponseDTO createEstado (EstadoRequestDTO estadoRequestDTO);
    EstadoResponseDTO updateEstado (Long estadoPk, EstadoRequestDTO estadoRequestDTO);
    void deleteEstado(Long estadoPk);
}
