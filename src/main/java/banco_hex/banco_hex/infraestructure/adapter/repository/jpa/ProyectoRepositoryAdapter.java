package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Proyecto;
import banco_hex.banco_hex.domain.port.output.ProyectoPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.ProyectoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class ProyectoRepositoryAdapter implements ProyectoPort {

    private final ProyectoRepository proyectoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Proyecto> findAll() {
        return proyectoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Proyecto> findById(Long proyectoPk) {
        return proyectoRepository.findById(proyectoPk);
    }

    @Override
    public Proyecto save(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    @Override
    public void deleteById(Long proyectoPk) {
        proyectoRepository.deleteById(proyectoPk);
    }
}
