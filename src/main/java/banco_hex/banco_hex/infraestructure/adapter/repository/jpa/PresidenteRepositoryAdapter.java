package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Presidente;
import banco_hex.banco_hex.domain.port.output.PresidentePort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.PresidenteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class PresidenteRepositoryAdapter implements PresidentePort {

    private final PresidenteRepository presidenteRepository;

    @Override
    public List<Presidente> findAll() {
        return presidenteRepository.findAll();
    }

    @Override
    public Optional<Presidente> findById(Long presidentePk) {
        return presidenteRepository.findById(presidentePk);
    }

    @Override
    public Presidente save(Presidente presidente) {
        return presidenteRepository.save(presidente);
    }

    @Override
    public void deleteById(Long presidentePk) {
        presidenteRepository.deleteById(presidentePk);
    }
}