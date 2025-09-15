package banco_hex.banco_hex.infraestructure.adapter.repository.spring;

import banco_hex.banco_hex.domain.entity.Jerarquia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JerarquiaRepository extends JpaRepository<Jerarquia, Long> {

}
