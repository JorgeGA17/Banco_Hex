package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.PeriodoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PeriodoResponseDTO;

import java.util.List;

public interface PeriodoServicePort {
    List<PeriodoResponseDTO> getAllPeriodos();
    PeriodoResponseDTO getPeriodoById(Long periodoPk);
    PeriodoResponseDTO createPeriodo (PeriodoRequestDTO periodoRequestDTO);
    PeriodoResponseDTO updatePeriodo(Long periodoPk, PeriodoRequestDTO periodoRequestDTO);
    void deletePeriodo(Long periodoPk);
}
