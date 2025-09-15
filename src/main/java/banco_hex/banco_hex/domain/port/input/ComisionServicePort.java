package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.ComisionRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.ComisionResponseDTO;

import java.util.List;

public interface ComisionServicePort {
    List<ComisionResponseDTO> getAllComisiones();
    ComisionResponseDTO getComisionById(Long comisionPk) ;
    ComisionResponseDTO createComision (ComisionRequestDTO comisionRequestDTO);
    ComisionResponseDTO updateComision(Long comisionPk, ComisionRequestDTO comisionRequestDTO);
    void deleteComision(Long comisionPk);
}

