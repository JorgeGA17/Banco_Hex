package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Comision;
import banco_hex.banco_hex.domain.entity.Corte;

import java.util.List;
import java.util.Optional;

public interface CortePort {
    List<Corte> findAll();
    Optional<Corte> findById(Long cortePk);
    Corte save(Corte corte);
    void deleteById(Long cortePk);
}
