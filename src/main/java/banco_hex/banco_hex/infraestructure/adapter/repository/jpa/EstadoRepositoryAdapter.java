package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Estado;
import banco_hex.banco_hex.domain.port.output.EstadoPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.EstadoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class EstadoRepositoryAdapter implements EstadoPort {

    private final EstadoRepository estadoRepository;

    @Override
    public List<Estado> findAll() {
        return estadoRepository.findAll();
    }

    @Override
    public Optional<Estado> findById(Long estadoPk) {
        return estadoRepository.findById(estadoPk);
    }

    @Override
    public Estado save(Estado estado) {
        return estadoRepository.save(estado);
    }

    @Override
    public void deleteById(Long estadoPk) {
        estadoRepository.deleteById(estadoPk);
    }
}