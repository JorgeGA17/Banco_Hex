package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Especialidad;
import banco_hex.banco_hex.domain.port.input.EspecialidadServicePort;
import banco_hex.banco_hex.domain.port.output.EspecialidadPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.EspecialidadRepository;
import banco_hex.banco_hex.infraestructure.mapper.EspecialidadMapper;
import banco_hex.banco_hex.infraestructure.model.dto.EspecialidadRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EspecialidadResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;


@Service
@AllArgsConstructor
public class EspecialidadService implements EspecialidadServicePort {

    private EspecialidadPort especialidadPort;
    private EspecialidadMapper especialidadMapper;

    @Transactional(readOnly = true)
    public List<EspecialidadResponseDTO> getAllEspecialidades() {
        List<Especialidad> especialidades = especialidadPort.findAll();
        return especialidadMapper.convertToDTO(especialidades);
    }

    @Transactional(readOnly = true)
    public EspecialidadResponseDTO getEspecialidadById(Long especialidadPk) {
        Especialidad especialidad = especialidadPort.findById(especialidadPk)
                .orElseThrow(()-> new RuntimeException("Especialidad no encontrada: "+especialidadPk));
        return especialidadMapper.convertToDTO(especialidad);
    }

    @Transactional
    public EspecialidadResponseDTO createEspecialidad (EspecialidadRequestDTO especialidadRequestDTO) {
        Especialidad especialidad = especialidadMapper.convertToEntity(especialidadRequestDTO);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        especialidad.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        especialidad.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        especialidad.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        especialidad.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        especialidadPort.save(especialidad);
        return especialidadMapper.convertToDTO(especialidad);
    }

    @Transactional
    public  EspecialidadResponseDTO updateEspecialidad(Long especialidadPk, EspecialidadRequestDTO especialidadRequestDTO) {
        Especialidad especialidad = especialidadPort.findById(especialidadPk)
                .orElseThrow(()-> new RuntimeException("Especialidad no encontrada: "+ especialidadPk));
       especialidad.setXnombre(especialidadRequestDTO.getXnombre());

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        especialidad.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        especialidad.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        especialidad.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        especialidad.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        especialidad=especialidadPort.save(especialidad);
        return especialidadMapper.convertToDTO(especialidad);
    }

    @Transactional
    public void deleteEspecialidad(Long especialidadPk) {
        especialidadPort.deleteById(especialidadPk);}


}