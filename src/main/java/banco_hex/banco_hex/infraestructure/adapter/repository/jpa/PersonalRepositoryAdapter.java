package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Personal;
import banco_hex.banco_hex.domain.port.output.PersonalPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.PersonalRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class PersonalRepositoryAdapter implements PersonalPort {

    private final PersonalRepository personalRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Personal> findAll() {
        return personalRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Personal> findById(Long personalPk) {
        return personalRepository.findById(personalPk);
    }

    @Override
    public Personal save(Personal personal) {
        return personalRepository.save(personal);
    }

    @Override
    public void deleteById(Long personalPk) {
        personalRepository.deleteById(personalPk);
    }

    @Override
    public boolean existsByXnombreAndXapellido(String xnombre, String xapellido) {
        return false;
    }

    @Override
    public boolean existsByXnombreAndXapellidoAndUser_UserPkNot(String xnombre, String xapellido, Long userPk) {
        return false;
    }

    @Override
    public List<Personal> findAllById(List<Long> ids) {
        return personalRepository.findAllById(ids);
    }
}