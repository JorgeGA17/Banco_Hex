package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Eje;
import java.util.List;
import java.util.Optional;

public interface EjePort extends PortByIds<Eje>{
    List<Eje> findAll();
    Optional<Eje> findById(Long ejePk);
    Eje save(Eje eje);
    void deleteById(Long ejePk);
}
