package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Personal;
import banco_hex.banco_hex.domain.port.input.PersonalServicePort;
import banco_hex.banco_hex.domain.port.output.PersonalPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.PersonalRepository;
import banco_hex.banco_hex.infraestructure.mapper.PersonalMapper;
import banco_hex.banco_hex.infraestructure.model.dto.PersonalRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PersonalResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;

@Service
@AllArgsConstructor
public class PersonalService implements PersonalServicePort {

    private PersonalPort personalPort;
    private PersonalMapper personalMapper;

    @Transactional(readOnly = true)
    public List<PersonalResponseDTO> getAllPersonas() {
        List<Personal> personas =  personalPort.findAll();
        return personalMapper.convertToDTO(personas);
    }

    @Transactional(readOnly = true)
    public PersonalResponseDTO getPersonalById(Long personalPk) {
        Personal personal =  personalPort.findById(personalPk)
                .orElseThrow(() -> new RuntimeException("Personal no encontrado: " + personalPk));
        return personalMapper.convertToDTO(personal);
    }

    @Transactional
    public PersonalResponseDTO createPersonal(PersonalRequestDTO personalRequestDTO) {
        Personal personal = personalMapper.convertToEntity(personalRequestDTO);
        personal.setXnombreCompleto(personal.getXnombre() + " " + personal.getXapellido());

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        personal.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        personal.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        personal.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        personal.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable


        personalPort.save(personal);
        return personalMapper.convertToDTO(personal);
    }

    @Transactional
    public PersonalResponseDTO updatePersonal(Long personalPk, PersonalRequestDTO personalRequestDTO) {
        Personal personal =  personalPort.findById(personalPk)
                .orElseThrow(() -> new RuntimeException("Personal no encontrado: " + personalPk));

        personal.setXnombre(personalRequestDTO.getXnombre());
        personal.setXapellido(personalRequestDTO.getXapellido());
        personal.setXnombreCompleto(personal.getXnombre() + " " + personal.getXapellido());
        personal.setNnumeroDocumento(personalRequestDTO.getNnumeroDocumento());
        personal.setXtipoDocumento(personalRequestDTO.getXtipoDocumento());


        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        personal.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        personal.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        personal.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        personal.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        personal =  personalPort.save(personal);
        return personalMapper.convertToDTO(personal);
    }

    @Transactional
    public void deletePersonal(Long personalPk) {
        personalPort.deleteById(personalPk);
    }
}