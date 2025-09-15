package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Especialidad;
import banco_hex.banco_hex.domain.entity.Estado;

import java.util.List;
import java.util.Optional;

public interface EstadoPort {
    List<Estado> findAll();
    Optional<Estado> findById(Long estadoPk);
    Estado save(Estado estado);
    void deleteById(Long estadoPk);
}
