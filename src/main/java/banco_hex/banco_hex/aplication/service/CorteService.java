package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Corte;
import banco_hex.banco_hex.domain.port.input.CorteServicePort;
import banco_hex.banco_hex.domain.port.output.CortePort;
import banco_hex.banco_hex.infraestructure.mapper.CorteMapper;
import banco_hex.banco_hex.infraestructure.model.dto.CorteRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.CorteResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;


@Service
@AllArgsConstructor

public class CorteService implements CorteServicePort {

    private CortePort cortePort;
    private CorteMapper corteMapper;

    @Transactional(readOnly = true)
    public List<CorteResponseDTO> getAllCortes() {
        List<Corte> cortes = cortePort.findAll();
        return corteMapper.convertToDTO(cortes);
    }

    @Transactional(readOnly = true)
    public CorteResponseDTO getCorteById(Long cortePk) {
        Corte corte = cortePort.findById(cortePk)
                .orElseThrow(()-> new RuntimeException("Corte no encontrada: "+cortePk));
        return corteMapper.convertToDTO(corte);
    }

    @Transactional
    public CorteResponseDTO createCorte (CorteRequestDTO corteRequestDTO) {
        Corte corte = corteMapper.convertToEntity(corteRequestDTO);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        corte.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        corte.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        corte.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        corte.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        cortePort.save(corte);
        return corteMapper.convertToDTO(corte);
    }

    @Transactional
    public  CorteResponseDTO updateCorte(Long cortePk, CorteRequestDTO corteRequestDTO) {
        Corte corte = cortePort.findById(cortePk)
                .orElseThrow(()-> new RuntimeException("Corte no encontrada: "+cortePk));
      corte.setXnombre(corteRequestDTO.getXnombre());
      corte.setXnombreCorto(corteRequestDTO.getXnombreCorto());

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        corte.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        corte.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        corte.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        corte.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable


        corte=cortePort.save(corte);
        return corteMapper.convertToDTO(corte);
    }

    @Transactional
    public void deleteCorte(Long cortePk) {
        cortePort.deleteById(cortePk);}


}
