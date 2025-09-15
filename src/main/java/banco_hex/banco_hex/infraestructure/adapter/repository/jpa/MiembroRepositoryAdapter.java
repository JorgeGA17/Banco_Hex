package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Miembro;
import banco_hex.banco_hex.domain.port.output.MiembroPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.MiembroRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class MiembroRepositoryAdapter implements MiembroPort {

    private final MiembroRepository miembroRepository;

    @Override
    public List<Miembro> findAll() {
        return miembroRepository.findAll();
    }

    @Override
    public Optional<Miembro> findById(Long miembroPk) {
        return miembroRepository.findById(miembroPk);
    }

    @Override
    public Miembro save(Miembro miembro) {
        return miembroRepository.save(miembro);
    }

    @Override
    public void deleteById(Long miembroPk) {
        miembroRepository.deleteById(miembroPk);
    }
}