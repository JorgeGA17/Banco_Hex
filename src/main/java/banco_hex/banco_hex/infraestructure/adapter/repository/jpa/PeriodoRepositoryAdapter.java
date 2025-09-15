package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Periodo;
import banco_hex.banco_hex.domain.port.output.PeriodoPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.PeriodoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class PeriodoRepositoryAdapter implements PeriodoPort {

    private final PeriodoRepository periodoRepository;

    @Override
    public List<Periodo> findAll() {
        return periodoRepository.findAll();
    }

    @Override
    public Optional<Periodo> findById(Long periodoPk) {
        return periodoRepository.findById(periodoPk);
    }

    @Override
    public Periodo save(Periodo periodo) {
        return periodoRepository.save(periodo);
    }

    @Override
    public void deleteById(Long periodoPk) {
        periodoRepository.deleteById(periodoPk);
    }
}