package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Cargo;
import banco_hex.banco_hex.domain.entity.Comision;
import banco_hex.banco_hex.domain.entity.Miembro;
import banco_hex.banco_hex.domain.entity.Personal;
import banco_hex.banco_hex.domain.port.input.MiembroServicePort;
import banco_hex.banco_hex.domain.port.output.CargoPort;
import banco_hex.banco_hex.domain.port.output.ComisionPort;
import banco_hex.banco_hex.domain.port.output.MiembroPort;
import banco_hex.banco_hex.domain.port.output.PersonalPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.CargoRepository;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.ComisionRepository;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.MiembroRepository;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.PersonalRepository;
import banco_hex.banco_hex.infraestructure.mapper.MiembroMapper;
import banco_hex.banco_hex.infraestructure.model.dto.MiembroRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.MiembroResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;


@Service
@AllArgsConstructor
public class MiembroService implements MiembroServicePort {

    private final ComisionPort comisionPort;
    private final PersonalPort personalPort;
    private final CargoPort cargoPort;
    private MiembroPort miembroPort;
    private MiembroMapper miembroMapper;

    @Transactional(readOnly = true)
    public List<MiembroResponseDTO> getAllMiembros() {
        List<Miembro> miembros = miembroPort.findAll();
        return miembroMapper.convertToDTO(miembros);
    }

    @Transactional(readOnly = true)
    public MiembroResponseDTO getMiembroById(Long miembroPk) {
        Miembro miembro = miembroPort.findById(miembroPk)
                .orElseThrow(()-> new RuntimeException("Miembro no encontrado: "+miembroPk));
        return miembroMapper.convertToDTO(miembro);
    }

    @Transactional
    public MiembroResponseDTO createMiembro (MiembroRequestDTO miembroRequestDTO) {
        Miembro miembro = miembroMapper.convertToEntity(miembroRequestDTO);


        //Obtener y asignar entidades ManyToOne (Corte y Periodo)
        Comision comision = comisionPort.findById(miembroRequestDTO.getComisionId())
                .orElseThrow(() -> new RuntimeException("Comision no encontrado con ID: " + miembroRequestDTO.getComisionId()));
        Personal personal = personalPort.findById(miembroRequestDTO.getPersonalId())
                .orElseThrow(() -> new RuntimeException("Personal no encontrado con ID: " + miembroRequestDTO.getPersonalId()));
        Cargo cargo = cargoPort.findById(miembroRequestDTO.getCargoId())
                .orElseThrow(() -> new RuntimeException("Cargo no encontrado con ID: " + miembroRequestDTO.getCargoId()));

        miembro.setComisionfk(comision);
        miembro.setPersonalfk(personal);
        miembro.setCargofk(cargo);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        miembro.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        miembro.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        miembro.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        miembro.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        miembroPort.save(miembro);
        return miembroMapper.convertToDTO(miembro);
    }

    @Transactional
    public MiembroResponseDTO updateMiembro(Long miembroPk, MiembroRequestDTO miembroRequestDTO) {
        Miembro miembro = miembroPort.findById(miembroPk)
                .orElseThrow(()-> new RuntimeException("Miembro no encontrado: "+miembroPk));

        //Obtener y asignar entidades ManyToOne (Corte y Periodo)
        Comision comision = comisionPort.findById(miembroRequestDTO.getComisionId())
                .orElseThrow(() -> new RuntimeException("Comision no encontrado con ID: " + miembroRequestDTO.getComisionId()));
        Personal personal = personalPort.findById(miembroRequestDTO.getPersonalId())
                .orElseThrow(() -> new RuntimeException("Personal no encontrado con ID: " + miembroRequestDTO.getPersonalId()));
        Cargo cargo = cargoPort.findById(miembroRequestDTO.getCargoId())
                .orElseThrow(() -> new RuntimeException("Cargo no encontrado con ID: " + miembroRequestDTO.getCargoId()));

        miembro.setComisionfk(comision);
        miembro.setPersonalfk(personal);
        miembro.setCargofk(cargo);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        miembro.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        miembro.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        miembro.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        miembro.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        miembro=miembroPort.save(miembro);
        return miembroMapper.convertToDTO(miembro);
    }

    @Transactional
    public void deleteMiembro(Long miembroPk) {
        miembroPort.deleteById(miembroPk);
    }
}
