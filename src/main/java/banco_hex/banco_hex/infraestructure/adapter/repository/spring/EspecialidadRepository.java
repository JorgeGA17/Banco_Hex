package banco_hex.banco_hex.infraestructure.adapter.repository.spring;


import banco_hex.banco_hex.domain.entity.Especialidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EspecialidadRepository extends JpaRepository<Especialidad, Long> {

}
