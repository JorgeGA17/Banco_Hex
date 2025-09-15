package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Corte;
import banco_hex.banco_hex.domain.entity.Estado;
import banco_hex.banco_hex.domain.entity.Proyecto;
import banco_hex.banco_hex.domain.port.input.ProyectoServicePort;
import banco_hex.banco_hex.domain.port.output.*;
import banco_hex.banco_hex.infraestructure.mapper.ProyectoMapper;
import banco_hex.banco_hex.infraestructure.model.dto.ProyectoRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.ProyectoResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;

@Service
@AllArgsConstructor
public class ProyectoService implements ProyectoServicePort {

    private final ProyectoPort proyectoPort;
    private final ProyectoMapper proyectoMapper;
    private final CortePort cortePort;
    private final EstadoPort estadoPort;
    private final EspecialidadPort especialidadPort;
    private final JerarquiaPort jerarquiaPort;
    private final EjePort ejePort;
    private final EtiquetaPort etiquetaPort;
    private final PersonalPort personalPort;


    private <T> List<T> findAndGetEntitiesByIds(List<Long> ids, PortByIds<T> port, String entityName) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }
        List<T> entities = port.findAllById(ids);
        if (entities.size() != ids.size()) {
            throw new RuntimeException("Error: No todas las " + entityName + " fueron encontradas con los IDs proporcionados.");
        }
        return entities;
    }

    @Transactional(readOnly = true)
    public List<ProyectoResponseDTO> getAllProyectos() {
        List<Proyecto> proyectos = proyectoPort.findAll();
        return proyectoMapper.convertToDTO(proyectos);
    }

    @Transactional(readOnly = true)
    public ProyectoResponseDTO getProyectoById(Long proyectopk) {
        Proyecto proyecto = proyectoPort.findById(proyectopk)
                .orElseThrow(()-> new RuntimeException("Proyecto no encontrado: " + proyectopk));
        return proyectoMapper.convertToDTO(proyecto);
    }

    @Transactional
    public ProyectoResponseDTO createProyecto(ProyectoRequestDTO proyectoRequestDTO) {
        // 1. Mapear DTO a entidad Proyecto (campos básicos)
        Proyecto proyecto = proyectoMapper.convertToEntity(proyectoRequestDTO);

        // 2. Asignar la fecha de registro


        // 3. Obtener y asignar entidades ManyToOne (Corte y Estado)
        Corte corte = cortePort.findById(proyectoRequestDTO.getCorteId())
                .orElseThrow(() -> new RuntimeException("Corte no encontrado con ID: " + proyectoRequestDTO.getCorteId()));
        Estado estado = estadoPort.findById(proyectoRequestDTO.getEstadoId())
                .orElseThrow(() -> new RuntimeException("Estado no encontrado con ID: " + proyectoRequestDTO.getEstadoId()));
        proyecto.setCortefk(corte);
        proyecto.setEstadofk(estado);

        // 4. Obtener y asignar colecciones ManyToMany usando el método auxiliar
        proyecto.setEspecialidades(findAndGetEntitiesByIds(proyectoRequestDTO.getEspecialidadIds(), especialidadPort, "Especialidad"));
        proyecto.setJerarquias(findAndGetEntitiesByIds(proyectoRequestDTO.getJerarquiaIds(), jerarquiaPort, "Jerarquía"));
        proyecto.setEjes(findAndGetEntitiesByIds(proyectoRequestDTO.getEjeIds(), ejePort, "Eje"));
        proyecto.setEtiquetas(findAndGetEntitiesByIds(proyectoRequestDTO.getEtiquetaIds(), etiquetaPort, "Etiqueta"));
        proyecto.setPersonal(findAndGetEntitiesByIds(proyectoRequestDTO.getPersonalIds(), personalPort, "Personal"));

        // 5. Calcular y asignar npeso
        Integer npeso = proyecto.getXimpacto() + proyecto.getXinnovacion() + proyecto.getXsostenibilidad() + proyecto.getXreplicabilidad();
        proyecto.setNpeso(npeso);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        proyecto.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        proyecto.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        proyecto.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        proyecto.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        // 6. Guardar el proyecto y convertir a DTO de respuesta
        proyectoPort.save(proyecto);
        return proyectoMapper.convertToDTO(proyecto);
    }

    @Transactional
    public ProyectoResponseDTO updateProyecto(Long proyectopk, ProyectoRequestDTO proyectoRequestDTO) {
        // 1. Encontrar el proyecto existente
        Proyecto proyecto = proyectoPort.findById(proyectopk)
                .orElseThrow(()-> new RuntimeException("Proyecto no encontrado: " + " " +proyectopk));

        // 2. Actualizar campos directos del DTO (ModelMapper podría ayudar aquí, pero manual es explícito)
        proyecto.setXnombreProyecto(proyectoRequestDTO.getXnombreProyecto());
        proyecto.setXproblematica(proyectoRequestDTO.getXproblematica());
        proyecto.setXresumen(proyectoRequestDTO.getXresumen());
        proyecto.setXobjetivoGeneral(proyectoRequestDTO.getXobjetivoGeneral());
        proyecto.setXinnovacion(proyectoRequestDTO.getXinnovacion());
        proyecto.setXimpacto(proyectoRequestDTO.getXimpacto());
        proyecto.setXsostenibilidad(proyectoRequestDTO.getXsostenibilidad());
        proyecto.setXreplicabilidad(proyectoRequestDTO.getXreplicabilidad());
        proyecto.setXconceptoEval(proyectoRequestDTO.getXconceptoEval());
        proyecto.setXdescripEval(proyectoRequestDTO.getXdescripEval());


        // 3. Actualizar relaciones ManyToOne si se proporcionan nuevos IDs (similar a create)
        Corte corte = cortePort.findById(proyectoRequestDTO.getCorteId())
                .orElseThrow(() -> new RuntimeException("Corte no encontrado con ID: " + proyectoRequestDTO.getCorteId()));
        Estado estado = estadoPort.findById(proyectoRequestDTO.getEstadoId())
                .orElseThrow(() -> new RuntimeException("Estado no encontrado con ID: " + proyectoRequestDTO.getEstadoId()));
        proyecto.setCortefk(corte);
        proyecto.setEstadofk(estado);


        // 4. Actualizar colecciones ManyToMany (se sobrescriben con las nuevas IDs)
        proyecto.setEspecialidades(findAndGetEntitiesByIds(proyectoRequestDTO.getEspecialidadIds(), especialidadPort, "Especialidad"));
        proyecto.setJerarquias(findAndGetEntitiesByIds(proyectoRequestDTO.getJerarquiaIds(), jerarquiaPort, "Jerarquía"));
        proyecto.setEjes(findAndGetEntitiesByIds(proyectoRequestDTO.getEjeIds(), ejePort, "Eje"));
        proyecto.setEtiquetas(findAndGetEntitiesByIds(proyectoRequestDTO.getEtiquetaIds(), etiquetaPort, "Etiqueta"));
        proyecto.setPersonal(findAndGetEntitiesByIds(proyectoRequestDTO.getPersonalIds(), personalPort, "Personal"));

        // 5. Recalcular npeso
        Integer npeso = proyecto.getXimpacto() + proyecto.getXinnovacion() + proyecto.getXsostenibilidad() + proyecto.getXreplicabilidad();
        proyecto.setNpeso(npeso);

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        proyecto.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        proyecto.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        proyecto.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        proyecto.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        // 6. Guardar los cambios y convertir a DTO de respuesta
        proyecto = proyectoPort.save(proyecto);
        return proyectoMapper.convertToDTO(proyecto);
    }

    @Transactional
    public void deleteProyecto(Long proyectopk) {
        proyectoPort.deleteById(proyectopk);
    }
}