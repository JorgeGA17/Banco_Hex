package banco_hex.banco_hex.infraestructure.adapter.repository.spring;

import banco_hex.banco_hex.domain.entity.Personal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonalRepository extends JpaRepository<Personal, Long> {

    boolean existsByXnombreAndXapellido(String xnombre, String xapellido);

    boolean existsByXnombreAndXapellidoAndUser_UserPkNot(String xnombre, String xapellido, Long userPk);


}
