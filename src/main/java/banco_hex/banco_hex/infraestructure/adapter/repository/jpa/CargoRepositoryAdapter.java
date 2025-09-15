package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Cargo;
import banco_hex.banco_hex.domain.port.output.CargoPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.CargoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor

public class CargoRepositoryAdapter implements CargoPort {

    private final CargoRepository cargoRepository;

    @Override
    public List<Cargo> findAll() {
        return cargoRepository.findAll();
    }

    @Override
    public Optional<Cargo> findById(Long id) {
        return cargoRepository.findById(id);
    }

    @Override
    public Cargo save(Cargo cargo) {
        return cargoRepository.save(cargo);
    }

    @Override
    public void deleteById(Long id) {
        cargoRepository.deleteById(id);
    }
}
