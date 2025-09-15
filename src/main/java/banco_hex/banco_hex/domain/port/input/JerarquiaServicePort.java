package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.JerarquiaRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.JerarquiaResponseDTO;

import java.util.List;

public interface JerarquiaServicePort {
    List<JerarquiaResponseDTO> getAllJerarquias();
    JerarquiaResponseDTO getJerarquiaById(Long jerarquiaPk);
    JerarquiaResponseDTO createJerarquia (JerarquiaRequestDTO jerarquiaRequestDTO);
    JerarquiaResponseDTO updateJerarquia (Long jerarquiaPk, JerarquiaRequestDTO jerarquiaRequestDTO);
    void deleteJerarquia(Long jerarquiaPk);
}
