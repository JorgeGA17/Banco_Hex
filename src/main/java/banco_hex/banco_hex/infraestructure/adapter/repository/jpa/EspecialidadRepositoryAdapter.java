package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Especialidad;
import banco_hex.banco_hex.domain.port.output.EspecialidadPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.EspecialidadRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class EspecialidadRepositoryAdapter implements EspecialidadPort {

    private final EspecialidadRepository especialidadRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Especialidad> findAll() {
        return especialidadRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Especialidad> findById(Long especialidadPk) {
        return especialidadRepository.findById(especialidadPk);
    }

    @Override
    public Especialidad save(Especialidad especialidad) {
        return especialidadRepository.save(especialidad);
    }

    @Override
    public void deleteById(Long especialidadPk) {
        especialidadRepository.deleteById(especialidadPk);
    }

    @Override
    public List<Especialidad> findAllById(List<Long> ids) {
        return especialidadRepository.findAllById(ids);
    }
}