package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.EtiquetaRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EtiquetaResponseDTO;

import java.util.List;

public interface EtiquetaServicePort {
    List<EtiquetaResponseDTO> getAllEtiquetas();
    EtiquetaResponseDTO getEtiquetaById(Long etiquetaPk);
    EtiquetaResponseDTO createEtiqueta(EtiquetaRequestDTO etiquetaRequestDTO);
    EtiquetaResponseDTO updateEtiqueta(Long etiquetaPk, EtiquetaRequestDTO etiquetaRequestDTO);
    void deleteEtiqueta(Long etiquetaPk);

}
