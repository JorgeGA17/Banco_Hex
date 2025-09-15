package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Role;
import banco_hex.banco_hex.domain.entity.User;
import banco_hex.banco_hex.domain.enums.ERole;

import java.util.List;
import java.util.Optional;

public interface RolePort {
    Optional<Role> findByName(ERole name);
    List<Role> findAll();
    Optional<Role> findById(Long rolePk);
    Role save(Role role);
    void deleteById(Long rolePk);


}
