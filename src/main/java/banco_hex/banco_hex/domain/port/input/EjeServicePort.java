package banco_hex.banco_hex.domain.port.input;


import banco_hex.banco_hex.infraestructure.model.dto.EjeRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EjeResponseDTO;

import java.util.List;

public interface EjeServicePort {
    List<EjeResponseDTO> getAllEjes();
    EjeResponseDTO getEjeById(Long ejePk);
    EjeResponseDTO createEje(EjeRequestDTO ejeRequestDTO);
    EjeResponseDTO updateEje(Long ejePk, EjeRequestDTO ejeRequestDTO);
    void deleteEje(Long ejePk);
}
