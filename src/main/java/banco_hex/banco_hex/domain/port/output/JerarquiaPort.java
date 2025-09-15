package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Jerarquia;

import java.util.List;
import java.util.Optional;

public interface JerarquiaPort extends PortByIds<Jerarquia> {
    List<Jerarquia> findAll();
    Optional<Jerarquia> findById(Long jerarquiaPk);
    Jerarquia save(Jerarquia jerarquia);
    void deleteById(Long jerarquiaPk);
}
