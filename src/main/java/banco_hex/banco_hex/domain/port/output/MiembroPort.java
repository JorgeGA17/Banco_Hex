package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Miembro;

import java.util.List;
import java.util.Optional;

public interface MiembroPort {
    List<Miembro> findAll();
    Optional<Miembro> findById(Long miembroPk);
    Miembro save(Miembro miembro);
    void deleteById(Long miembroPk);
}
