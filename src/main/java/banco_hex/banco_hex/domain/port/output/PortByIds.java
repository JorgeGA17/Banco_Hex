package banco_hex.banco_hex.domain.port.output;

import java.util.List;

public interface PortByIds<T> {
    List<T> findAllById(List<Long> ids);
}