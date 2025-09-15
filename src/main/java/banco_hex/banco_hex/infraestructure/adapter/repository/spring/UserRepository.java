package banco_hex.banco_hex.infraestructure.adapter.repository.spring;


import banco_hex.banco_hex.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByXcorreoInstitucional (String xcorreoInstitucional);

    Optional<User> findByXcorreoInstitucional(String xcorreoInstitucional);

}
