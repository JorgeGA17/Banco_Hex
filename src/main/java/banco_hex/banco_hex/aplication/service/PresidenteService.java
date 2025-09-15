package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Corte;
import banco_hex.banco_hex.domain.entity.Periodo;
import banco_hex.banco_hex.domain.entity.Personal;
import banco_hex.banco_hex.domain.entity.Presidente;
import banco_hex.banco_hex.domain.port.input.PresidenteServicePort;
import banco_hex.banco_hex.domain.port.output.CortePort;
import banco_hex.banco_hex.domain.port.output.PeriodoPort;
import banco_hex.banco_hex.domain.port.output.PersonalPort;
import banco_hex.banco_hex.domain.port.output.PresidentePort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.CorteRepository;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.PeriodoRepository;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.PersonalRepository;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.PresidenteRepository;
import banco_hex.banco_hex.infraestructure.mapper.PresidenteMapper;
import banco_hex.banco_hex.infraestructure.model.dto.PresidenteRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PresidenteResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;

@Service
@AllArgsConstructor
public class PresidenteService implements PresidenteServicePort {

    private final PeriodoPort periodoPort;
    private final PersonalPort personalPort;
    private final CortePort cortePort;
    private PresidentePort presidentePort;
    private PresidenteMapper presidenteMapper;

    @Transactional(readOnly = true)
    public List<PresidenteResponseDTO> getAllPresidentes() {
        List<Presidente> presidentes = presidentePort.findAll();
        return presidenteMapper.convertToDTO(presidentes);
    }

    @Transactional(readOnly = true)
    public PresidenteResponseDTO getPresidenteById(Long presidentePk) {
        Presidente presidente = presidentePort.findById(presidentePk)
                .orElseThrow(()-> new RuntimeException("Presidente no encontrado"+presidentePk));
        return presidenteMapper.convertToDTO(presidente);
    }

    @Transactional
    public PresidenteResponseDTO createPresidente(PresidenteRequestDTO presidenteRequestDTO) {
        Presidente presidente = presidenteMapper.convertToEntity(presidenteRequestDTO);


        //Obtener y asignar entidades ManyToOne (Corte y Periodo)
        Periodo periodo = periodoPort.findById(presidenteRequestDTO.getPeriodoId())
                .orElseThrow(() -> new RuntimeException("Periodo no encontrado con ID: " + presidenteRequestDTO.getPeriodoId()));
        Personal personal = personalPort.findById(presidenteRequestDTO.getPersonalId())
                .orElseThrow(() -> new RuntimeException("Personal no encontrado con ID: " + presidenteRequestDTO.getPersonalId()));
        Corte corte = cortePort.findById(presidenteRequestDTO.getCorteId())
                .orElseThrow(() -> new RuntimeException("Corte no encontrado con ID: " + presidenteRequestDTO.getCorteId()));

        presidente.setPeriodofk(periodo);
        presidente.setPersonalfk(personal);
        presidente.setCortefk(corte);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        presidente.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        presidente.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        presidente.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        presidente.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        presidentePort.save(presidente);
        return presidenteMapper.convertToDTO(presidente);
    }

    @Transactional
    public PresidenteResponseDTO updatePresidente(Long presidentePk, PresidenteRequestDTO presidenteRequestDTO) {
        Presidente presidente = presidentePort.findById(presidentePk)
                .orElseThrow(()-> new RuntimeException("Presidente no encontrado: "+presidentePk));

        //Obtener y asignar entidades ManyToOne (Corte y Periodo)
        Periodo periodo = periodoPort.findById(presidenteRequestDTO.getPeriodoId())
                .orElseThrow(() -> new RuntimeException("Periodo no encontrado con ID: " + presidenteRequestDTO.getPeriodoId()));
        Personal personal = personalPort.findById(presidenteRequestDTO.getPersonalId())
                .orElseThrow(() -> new RuntimeException("Personal no encontrado con ID: " + presidenteRequestDTO.getPersonalId()));
        Corte corte = cortePort.findById(presidenteRequestDTO.getCorteId())
                .orElseThrow(() -> new RuntimeException("Corte no encontrado con ID: " + presidenteRequestDTO.getCorteId()));

        presidente.setPeriodofk(periodo);
        presidente.setPersonalfk(personal);
        presidente.setCortefk(corte);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        presidente.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        presidente.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        presidente.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        presidente.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        presidente=presidentePort.save(presidente);
        return presidenteMapper.convertToDTO(presidente);
    }

    @Transactional
    public void deletePresidente(Long presidentePk) {
        presidentePort.deleteById(presidentePk);
    }
}
