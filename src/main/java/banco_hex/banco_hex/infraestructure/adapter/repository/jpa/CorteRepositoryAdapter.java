package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Corte;
import banco_hex.banco_hex.domain.port.output.CortePort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.CorteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class CorteRepositoryAdapter implements CortePort {

    private final CorteRepository corteRepository;

    @Override
    public List<Corte> findAll() {
        return corteRepository.findAll();
    }

    @Override
    public Optional<Corte> findById(Long cortePk) {
        return corteRepository.findById(cortePk);
    }

    @Override
    public Corte save(Corte corte) {
        return corteRepository.save(corte);
    }

    @Override
    public void deleteById(Long cortePk) {
        corteRepository.deleteById(cortePk);
    }
}