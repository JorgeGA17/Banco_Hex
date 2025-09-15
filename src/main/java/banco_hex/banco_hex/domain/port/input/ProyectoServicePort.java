package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.ProyectoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.ProyectoResponseDTO;

import java.util.List;

public interface ProyectoServicePort {
    List<ProyectoResponseDTO> getAllProyectos();
    ProyectoResponseDTO getProyectoById(Long proyectopk);
    ProyectoResponseDTO createProyecto(ProyectoRequestDTO proyectoRequestDTO);
    ProyectoResponseDTO updateProyecto(Long proyectopk, ProyectoRequestDTO proyectoRequestDTO);
    void deleteProyecto(Long proyectopk);

}
