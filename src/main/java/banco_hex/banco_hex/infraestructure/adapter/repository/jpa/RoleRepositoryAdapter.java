package banco_hex.banco_hex.infraestructure.adapter.repository.jpa;

import banco_hex.banco_hex.domain.entity.Role;
import banco_hex.banco_hex.domain.enums.ERole;
import banco_hex.banco_hex.domain.port.output.RolePort;
import banco_hex.banco_hex.infraestructure.adapter.repository.spring.RoleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class RoleRepositoryAdapter implements RolePort {

    private final RoleRepository roleRepository;

    @Override
    public Optional<Role> findByName(ERole name) {
        return Optional.empty();
    }

    @Override
    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    @Override
    public Optional<Role> findById(Long rolePk) {
        return roleRepository.findById(rolePk);
    }

    @Override
    public Role save(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public void deleteById(Long rolePk) {
        roleRepository.deleteById(rolePk);
    }
}