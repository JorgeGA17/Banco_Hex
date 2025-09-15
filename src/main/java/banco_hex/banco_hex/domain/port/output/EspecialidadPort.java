package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Especialidad;

import java.util.List;
import java.util.Optional;

public interface EspecialidadPort extends PortByIds<Especialidad>{
    List<Especialidad> findAll();
    Optional<Especialidad> findById(Long especialidadPk);
    Especialidad save(Especialidad especialidad);
    void deleteById(Long especialidadPk);
}
