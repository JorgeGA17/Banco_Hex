package banco_hex.banco_hex.infraestructure.adapter.repository.spring;

import banco_hex.banco_hex.domain.entity.Role;
import banco_hex.banco_hex.domain.enums.ERole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    //Buscar Rol x nombre
    Optional<Role> findByName(ERole name);

}
