package banco_hex.banco_hex.aplication.service;


import banco_hex.banco_hex.domain.entity.Eje;
import banco_hex.banco_hex.domain.port.input.EjeServicePort;
import banco_hex.banco_hex.domain.port.output.EjePort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.EjeRepository;
import banco_hex.banco_hex.infraestructure.mapper.EjeMapper;
import banco_hex.banco_hex.infraestructure.model.dto.EjeRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EjeResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;

@Service
@AllArgsConstructor
public class EjeService implements EjeServicePort{
        private EjePort ejePort;
        private EjeMapper ejeMapper;

        @Transactional(readOnly = true)
        public List<EjeResponseDTO> getAllEjes() {
            List<Eje> ejes = ejePort.findAll();
            return ejeMapper.convertToDTO(ejes);
        }

        @Transactional(readOnly = true)
        public EjeResponseDTO getEjeById(Long ejePk) {
            Eje eje = ejePort.findById(ejePk)
                    .orElseThrow(() -> new RuntimeException("Eje no encontrado: " + ejePk));
            return ejeMapper.convertToDTO(eje);
        }

        @Transactional
        public EjeResponseDTO createEje(EjeRequestDTO ejeRequestDTO) {
            Eje eje = ejeMapper.convertToEntity(ejeRequestDTO);

            // Llenar los campos de auditoría que requieren información del contexto de la solicitud
            eje.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
            eje.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
            eje.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
            eje.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

            ejePort.save(eje);
            return ejeMapper.convertToDTO(eje);
        }

        @Transactional
        public EjeResponseDTO updateEje(Long ejePk, EjeRequestDTO ejeRequestDTO) {
            Eje eje = ejePort.findById(ejePk)
                    .orElseThrow(() -> new RuntimeException("Eje no encontrado: " + ejePk));
            eje.setXnombre(ejeRequestDTO.getXnombre());
            eje.setXresumen(ejeRequestDTO.getXresumen());

            // Llenar los campos de auditoría que requieren información del contexto de la solicitud
            eje.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
            eje.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
            eje.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
            eje.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

            eje = ejePort.save(eje);
            return ejeMapper.convertToDTO(eje);
        }

        @Transactional
        public void deleteEje(Long ejePk) {
            ejePort.deleteById(ejePk);
        }
}
