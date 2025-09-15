package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Proyecto;

import java.util.List;
import java.util.Optional;

public interface ProyectoPort {
    List<Proyecto> findAll();
    Optional<Proyecto> findById(Long proyectoPk);
    Proyecto save(Proyecto proyecto);
    void deleteById(Long proyectoPk);
}
