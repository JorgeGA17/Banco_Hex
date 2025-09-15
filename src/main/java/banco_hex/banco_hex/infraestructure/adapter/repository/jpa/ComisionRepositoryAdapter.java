package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Comision;
import banco_hex.banco_hex.domain.port.output.ComisionPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.ComisionRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor

public class ComisionRepositoryAdapter implements ComisionPort {

    private final ComisionRepository comisionRepository;

    @Override
    public List<Comision> findAll() {
        return comisionRepository.findAll();
    }

    @Override
    public Optional<Comision> findById(Long comisionPk) {
        return comisionRepository.findById(comisionPk);
    }

    @Override
    public Comision save(Comision comision) {
        return comisionRepository.save(comision);
    }

    @Override
    public void deleteById(Long comisionPk) {
        comisionRepository.deleteById(comisionPk);
    }

}
