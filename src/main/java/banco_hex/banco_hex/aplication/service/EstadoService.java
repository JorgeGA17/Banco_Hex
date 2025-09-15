package banco_hex.banco_hex.aplication.service;


import banco_hex.banco_hex.domain.entity.Estado;
import banco_hex.banco_hex.domain.port.input.EstadoServicePort;
import banco_hex.banco_hex.domain.port.output.EstadoPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.EstadoRepository;
import banco_hex.banco_hex.infraestructure.mapper.EstadoMapper;
import banco_hex.banco_hex.infraestructure.model.dto.EstadoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EstadoResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;


@Service
@AllArgsConstructor
public class EstadoService implements EstadoServicePort {

    private EstadoPort estadoPort;
    private EstadoMapper estadoMapper;

    @Transactional(readOnly = true)
    public List<EstadoResponseDTO> getAllEstados() {
        List<Estado> estados = estadoPort.findAll();
        return estadoMapper.convertToDTO(estados);
    }

    @Transactional(readOnly = true)
    public EstadoResponseDTO getEstadoById(Long estadoPk) {
        Estado estado = estadoPort.findById(estadoPk)
                .orElseThrow(()-> new RuntimeException("Estado no encontrado: "+estadoPk));
        return estadoMapper.convertToDTO(estado);
    }

    @Transactional
    public EstadoResponseDTO createEstado (EstadoRequestDTO estadoRequestDTO) {
        Estado estado = estadoMapper.convertToEntity(estadoRequestDTO);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        estado.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        estado.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        estado.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        estado.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable


        estadoPort.save(estado);
        return estadoMapper.convertToDTO(estado);
    }

    @Transactional
    public  EstadoResponseDTO updateEstado (Long estadoPk, EstadoRequestDTO estadoRequestDTO) {
        Estado estado = estadoPort.findById(estadoPk)
                .orElseThrow(()-> new RuntimeException("Estado no encontrada: "+estadoPk));
        estado.setXnombre(estadoRequestDTO.getXnombre());
        estado.setXresumen(estadoRequestDTO.getXresumen());

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        estado.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        estado.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        estado.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        estado.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        estado=estadoPort.save(estado);
        return estadoMapper.convertToDTO(estado);
    }

    @Transactional
    public void deleteEstado(Long estadoPk) {
        estadoPort.deleteById(estadoPk);}
}
