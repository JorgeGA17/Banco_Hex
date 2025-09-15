package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Comision;

import java.util.List;
import java.util.Optional;

public interface ComisionPort {

    List<Comision> findAll();
    Optional<Comision> findById(Long comisionPk);
    Comision save(Comision comision);
    void deleteById(Long comisionPk);
}
