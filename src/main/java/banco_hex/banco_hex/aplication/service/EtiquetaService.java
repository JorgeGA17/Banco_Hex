package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Etiqueta;
import banco_hex.banco_hex.domain.port.input.EtiquetaServicePort;
import banco_hex.banco_hex.domain.port.output.EtiquetaPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.EtiquetaRepository;
import banco_hex.banco_hex.infraestructure.mapper.EtiquetaMapper;
import banco_hex.banco_hex.infraestructure.model.dto.EtiquetaRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EtiquetaResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;

@Service
@AllArgsConstructor
public class EtiquetaService implements EtiquetaServicePort {

    private EtiquetaPort etiquetaPort;
    private EtiquetaMapper etiquetaMapper;

    @Transactional(readOnly = true)
    public List<EtiquetaResponseDTO> getAllEtiquetas() {
        List<Etiqueta> etiquetas = etiquetaPort.findAll();
        return etiquetaMapper.convertToDTO(etiquetas);
    }

    @Transactional(readOnly = true)
    public EtiquetaResponseDTO getEtiquetaById(Long etiquetaPk) {
        Etiqueta etiqueta = etiquetaPort.findById(etiquetaPk)
                .orElseThrow(() -> new RuntimeException("Etiqueta no encontrada: " + etiquetaPk));
        return etiquetaMapper.convertToDTO(etiqueta);
    }

    @Transactional
    public EtiquetaResponseDTO createEtiqueta(EtiquetaRequestDTO etiquetaRequestDTO) {
        Etiqueta etiqueta = etiquetaMapper.convertToEntity(etiquetaRequestDTO);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        etiqueta.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        etiqueta.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        etiqueta.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        etiqueta.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        etiquetaPort.save(etiqueta);
        return etiquetaMapper.convertToDTO(etiqueta);
    }

    @Transactional
    public EtiquetaResponseDTO updateEtiqueta(Long etiquetaPk, EtiquetaRequestDTO etiquetaRequestDTO) {
        Etiqueta etiqueta = etiquetaPort.findById(etiquetaPk)
                .orElseThrow(() -> new RuntimeException("Etiqueta no encontrada: " + etiquetaPk));
        etiqueta.setXnombre(etiquetaRequestDTO.getXnombre());

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        etiqueta.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        etiqueta.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        etiqueta.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        etiqueta.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable


        etiqueta = etiquetaPort.save(etiqueta);
        return etiquetaMapper.convertToDTO(etiqueta);
    }

    @Transactional
    public void deleteEtiqueta(Long etiquetaPk) {
        etiquetaPort.deleteById(etiquetaPk);
    }
}
