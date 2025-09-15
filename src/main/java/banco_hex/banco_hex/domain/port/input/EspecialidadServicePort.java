package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.EspecialidadRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EspecialidadResponseDTO;

import java.util.List;

public interface EspecialidadServicePort {
    List<EspecialidadResponseDTO> getAllEspecialidades();
    EspecialidadResponseDTO getEspecialidadById(Long especialidadPk);
    EspecialidadResponseDTO createEspecialidad (EspecialidadRequestDTO especialidadRequestDTO);
    EspecialidadResponseDTO updateEspecialidad(Long especialidadPk, EspecialidadRequestDTO especialidadRequestDTO);
    void deleteEspecialidad(Long especialidadPk);

}
