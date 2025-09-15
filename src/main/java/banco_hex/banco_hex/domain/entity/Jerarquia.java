package banco_hex.banco_hex.domain.entity;


import banco_hex.banco_hex.infraestructure.audit.config.AuditableEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "jerarquia")
@NoArgsConstructor
@AllArgsConstructor
public class Jerarquia extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "jerarquia_pk")
    private Long jerarquiaPk;

    @Column(name ="x_nombre")
    private String xnombre;


}
