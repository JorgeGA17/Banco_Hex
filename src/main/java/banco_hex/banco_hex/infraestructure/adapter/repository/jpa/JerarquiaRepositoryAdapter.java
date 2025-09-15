package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Jerarquia;
import banco_hex.banco_hex.domain.port.output.JerarquiaPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.JerarquiaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class JerarquiaRepositoryAdapter implements JerarquiaPort {

    private final JerarquiaRepository jerarquiaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Jerarquia> findAll() {
        return jerarquiaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Jerarquia> findById(Long jerarquiaPk) {
        return jerarquiaRepository.findById(jerarquiaPk);
    }

    @Override
    public Jerarquia save(Jerarquia jerarquia) {
        return jerarquiaRepository.save(jerarquia);
    }

    @Override
    public void deleteById(Long jerarquiaPk) {
        jerarquiaRepository.deleteById(jerarquiaPk);
    }

    @Override
    public List<Jerarquia> findAllById(List<Long> ids) {
        return jerarquiaRepository.findAllById(ids);
    }
}