package banco_hex.banco_hex.infraestructure.adapter.repository.spring;

import banco_hex.banco_hex.domain.entity.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoRepository extends JpaRepository<Estado, Long> {


}
