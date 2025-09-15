package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Periodo;
import banco_hex.banco_hex.domain.port.input.PeriodoServicePort;
import banco_hex.banco_hex.domain.port.output.PeriodoPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.PeriodoRepository;
import banco_hex.banco_hex.infraestructure.mapper.PeriodoMapper;
import banco_hex.banco_hex.infraestructure.model.dto.PeriodoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PeriodoResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;


@Service
@AllArgsConstructor

public class PeriodoService implements PeriodoServicePort {

    private PeriodoPort periodoPort;
    private PeriodoMapper periodoMapper;

    @Transactional(readOnly = true)
    public List<PeriodoResponseDTO> getAllPeriodos() {
        List<Periodo> periodos = periodoPort.findAll();
        return periodoMapper.convertToDTO(periodos);
    }

    @Transactional(readOnly = true)
    public PeriodoResponseDTO getPeriodoById(Long periodoPk) {
        Periodo periodo = periodoPort.findById(periodoPk)
                .orElseThrow(()-> new RuntimeException("Periodo no encontrado: "+periodoPk));
        return periodoMapper.convertToDTO(periodo);
    }

    @Transactional
    public PeriodoResponseDTO createPeriodo (PeriodoRequestDTO periodoRequestDTO) {
        Periodo periodo = periodoMapper.convertToEntity(periodoRequestDTO);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        periodo.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        periodo.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        periodo.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        periodo.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        periodoPort.save(periodo);
        return periodoMapper.convertToDTO(periodo);
    }

    @Transactional
    public PeriodoResponseDTO updatePeriodo(Long periodoPk, PeriodoRequestDTO periodoRequestDTO) {
        Periodo periodo = periodoPort.findById(periodoPk)
                .orElseThrow(()-> new RuntimeException("Periodo no encontrado: "+periodoPk));
        periodo.setXnombre(periodoRequestDTO.getXnombre());

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        periodo.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        periodo.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        periodo.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        periodo.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable


        periodo=periodoPort.save(periodo);
        return periodoMapper.convertToDTO(periodo);
    }

    @Transactional
    public void deletePeriodo(Long periodoPk) {
        periodoPort.deleteById(periodoPk);
    }
}
