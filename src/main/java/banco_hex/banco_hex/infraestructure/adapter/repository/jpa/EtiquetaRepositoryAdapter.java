package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Etiqueta;
import banco_hex.banco_hex.domain.port.output.EtiquetaPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.EtiquetaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class EtiquetaRepositoryAdapter implements EtiquetaPort {

    private final EtiquetaRepository etiquetaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Etiqueta> findAll() {
        return etiquetaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Etiqueta> findById(Long etiquetaPk) {
        return etiquetaRepository.findById(etiquetaPk);
    }

    @Override
    public Etiqueta save(Etiqueta etiqueta) {
        return etiquetaRepository.save(etiqueta);
    }

    @Override
    public void deleteById(Long etiquetaPk) {
        etiquetaRepository.deleteById(etiquetaPk);
    }

    @Override
    public List<Etiqueta> findAllById(List<Long> ids) {
        return etiquetaRepository.findAllById(ids);
    }
}