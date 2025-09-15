package banco_hex.banco_hex.domain.port.output;

import banco_hex.banco_hex.domain.entity.Personal;
import java.util.List;
import java.util.Optional;

public interface PersonalPort extends  PortByIds<Personal> {

    List<Personal> findAll();
    Optional<Personal> findById(Long personalPk);
    Personal save(Personal personal);
    void deleteById(Long personalPk);
    boolean existsByXnombreAndXapellido(String xnombre, String xapellido);
    boolean existsByXnombreAndXapellidoAndUser_UserPkNot(String xnombre, String xapellido, Long userPk);

}
