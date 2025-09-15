package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Presidente;

import java.util.List;
import java.util.Optional;

public interface PresidentePort {
    List<Presidente> findAll();
    Optional<Presidente> findById(Long presidentePk);
    Presidente save(Presidente presidente);
    void deleteById(Long presidentePk);
}
