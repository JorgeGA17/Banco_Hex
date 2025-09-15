package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Jerarquia;
import banco_hex.banco_hex.domain.port.input.JerarquiaServicePort;
import banco_hex.banco_hex.domain.port.output.JerarquiaPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.JerarquiaRepository;
import banco_hex.banco_hex.infraestructure.mapper.JerarquiaMapper;
import banco_hex.banco_hex.infraestructure.model.dto.JerarquiaRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.JerarquiaResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;


@Service
@AllArgsConstructor
public class JerarquiaService implements JerarquiaServicePort {

    private JerarquiaPort jerarquiaPort;
    private JerarquiaMapper jerarquiaMapper;

    @Transactional(readOnly = true)
    public List<JerarquiaResponseDTO> getAllJerarquias() {
        List<Jerarquia> jerarquias = jerarquiaPort.findAll();
        return jerarquiaMapper.convertToDTO(jerarquias);
    }

    @Transactional(readOnly = true)
    public JerarquiaResponseDTO getJerarquiaById(Long jerarquiaPk) {
        Jerarquia jerarquia = jerarquiaPort.findById(jerarquiaPk)
                .orElseThrow(()-> new RuntimeException("Jerarquia no encontrada: "+jerarquiaPk));
        return jerarquiaMapper.convertToDTO(jerarquia);
    }

    @Transactional
    public JerarquiaResponseDTO createJerarquia (JerarquiaRequestDTO jerarquiaRequestDTO) {
        Jerarquia jerarquia = jerarquiaMapper.convertToEntity(jerarquiaRequestDTO);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        jerarquia.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        jerarquia.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        jerarquia.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        jerarquia.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        jerarquiaPort.save(jerarquia);
        return jerarquiaMapper.convertToDTO(jerarquia);
    }

    @Transactional
    public  JerarquiaResponseDTO updateJerarquia (Long jerarquiaPk, JerarquiaRequestDTO jerarquiaRequestDTO) {
        Jerarquia jerarquia = jerarquiaPort.findById(jerarquiaPk)
                .orElseThrow(()-> new RuntimeException("Jerarquia no encontrada: "+ jerarquiaPk));
        jerarquia.setXnombre(jerarquiaRequestDTO.getXnombre());

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        jerarquia.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        jerarquia.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        jerarquia.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        jerarquia.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        jerarquia=jerarquiaPort.save(jerarquia);
        return jerarquiaMapper.convertToDTO(jerarquia);
    }

    @Transactional
    public void deleteJerarquia(Long jerarquiaPk) {
        jerarquiaPort.deleteById(jerarquiaPk);}

}
