package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Eje;
import banco_hex.banco_hex.domain.port.output.EjePort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.EjeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class EjeRepositoryAdapter implements EjePort {

    private final EjeRepository ejeRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Eje> findAll() {
        return ejeRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Eje> findById(Long ejePk) {
        return ejeRepository.findById(ejePk);
    }

    @Override
    public Eje save(Eje eje) {
        return ejeRepository.save(eje);
    }

    @Override
    public void deleteById(Long ejePk) {
        ejeRepository.deleteById(ejePk);
    }


    @Override
    public List<Eje> findAllById(List<Long> ids) {
        return ejeRepository.findAllById(ids);
    }
}