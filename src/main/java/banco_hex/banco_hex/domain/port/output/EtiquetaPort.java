package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Etiqueta;

import java.util.List;
import java.util.Optional;

public interface EtiquetaPort extends PortByIds<Etiqueta> {
    List<Etiqueta> findAll();
    Optional<Etiqueta> findById(Long etiquetaPk);
    Etiqueta save(Etiqueta etiqueta);
    void deleteById(Long etiquetaPk);
}
