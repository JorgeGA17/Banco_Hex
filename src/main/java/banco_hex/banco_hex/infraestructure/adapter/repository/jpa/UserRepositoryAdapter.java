package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.User;
import banco_hex.banco_hex.domain.port.output.UserPort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class UserRepositoryAdapter implements UserPort {

    private final UserRepository userRepository;

    @Override
    public boolean existsByXcorreoInstitucional(String xcorreoInstitucional) {
        return false;
    }

    @Override
    public Optional<User> findByXcorreoInstitucional(String xcorreoInstitucional) {
        return Optional.empty();
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> findById(Long userPk) {
        return userRepository.findById(userPk);
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteById(Long userPk) {
        userRepository.deleteById(userPk);
    }
}