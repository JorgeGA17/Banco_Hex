package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Comision;
import banco_hex.banco_hex.domain.entity.Corte;
import banco_hex.banco_hex.domain.entity.Periodo;
import banco_hex.banco_hex.domain.port.input.ComisionServicePort;
import banco_hex.banco_hex.domain.port.output.ComisionPort;
import banco_hex.banco_hex.domain.port.output.CortePort;
import banco_hex.banco_hex.domain.port.output.PeriodoPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.ComisionRepository;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.CorteRepository;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.PeriodoRepository;
import banco_hex.banco_hex.infraestructure.mapper.ComisionMapper;
import banco_hex.banco_hex.infraestructure.model.dto.ComisionRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.ComisionResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;


@Service
@AllArgsConstructor
public class ComisionService implements ComisionServicePort {

    private ComisionPort comisionPort;
    private ComisionMapper comisionMapper;
    private final CortePort cortePort;
    private final PeriodoPort periodoPort;

    @Transactional(readOnly = true)
    public List<ComisionResponseDTO> getAllComisiones() {
        List<Comision> comisiones = comisionPort.findAll();
        return comisionMapper.convertToDTO(comisiones);
    }

    @Transactional(readOnly = true)
    public ComisionResponseDTO getComisionById(Long comisionPk) {
        Comision comision = comisionPort.findById(comisionPk)
                .orElseThrow(()-> new RuntimeException("Comision no encontrada"+comisionPk));
        return comisionMapper.convertToDTO(comision);
    }

    @Transactional
    public ComisionResponseDTO createComision (ComisionRequestDTO comisionRequestDTO) {
        Comision comision = comisionMapper.convertToEntity(comisionRequestDTO);


        //Obtener y asignar entidades ManyToOne (Corte y Periodo)
        Corte corte = cortePort.findById(comisionRequestDTO.getCorteId())
                .orElseThrow(() -> new RuntimeException("Corte no encontrado con ID: " + comisionRequestDTO.getCorteId()));
        Periodo periodo = periodoPort.findById(comisionRequestDTO.getPeriodoId())
                .orElseThrow(() -> new RuntimeException("Periodo no encontrado con ID: " + comisionRequestDTO.getPeriodoId()));
        comision.setCortefk(corte);
        comision.setPeriodofk(periodo);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        comision.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        comision.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        comision.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        comision.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        comisionPort.save(comision);
        return comisionMapper.convertToDTO(comision);
    }

    @Transactional
    public ComisionResponseDTO updateComision(Long comisionPk, ComisionRequestDTO comisionRequestDTO) {
        Comision comision = comisionPort.findById(comisionPk)
                .orElseThrow(()-> new RuntimeException("Comision no encontrada"+comisionPk));
        comision.setXdescripcion(comisionRequestDTO.getXdescripcion());
        //Obtener y asignar entidades ManyToOne (Corte y Periodo)
        Corte corte = cortePort.findById(comisionRequestDTO.getCorteId())
                .orElseThrow(() -> new RuntimeException("Corte no encontrado con ID: " + comisionRequestDTO.getCorteId()));
        Periodo periodo = periodoPort.findById(comisionRequestDTO.getPeriodoId())
                .orElseThrow(() -> new RuntimeException("Periodo no encontrado con ID: " + comisionRequestDTO.getPeriodoId()));
        comision.setCortefk(corte);
        comision.setPeriodofk(periodo);


        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        comision.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        comision.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        comision.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        comision.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable


        comision=comisionPort.save(comision);
        return comisionMapper.convertToDTO(comision);
    }

    @Transactional
    public void deleteComision(Long comisionPk) {
        comisionPort.deleteById(comisionPk);
    }
}
