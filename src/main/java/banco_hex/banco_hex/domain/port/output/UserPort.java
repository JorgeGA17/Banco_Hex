package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Proyecto;
import banco_hex.banco_hex.domain.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserPort {

    boolean existsByXcorreoInstitucional (String xcorreoInstitucional);

    Optional<User> findByXcorreoInstitucional(String xcorreoInstitucional);


    List<User> findAll();
    Optional<User> findById(Long userPk);
    User save(User user);
    void deleteById(Long userPk);


}
