package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Cargo;

import java.util.List;
import java.util.Optional;

public interface CargoPort {
    List<Cargo> findAll();
    Optional<Cargo> findById(Long cargoPk);
    Cargo save(Cargo cargo);
    void deleteById(Long cargoPk);
}
