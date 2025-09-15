package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Periodo;

import java.util.List;
import java.util.Optional;

public interface PeriodoPort {
    List<Periodo> findAll();
    Optional<Periodo> findById(Long periodoPk);
    Periodo save(Periodo periodo);
    void deleteById(Long periodoPk);
}
