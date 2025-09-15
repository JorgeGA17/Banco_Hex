package banco_hex.banco_hex.domain.entity;


import banco_hex.banco_hex.infraestructure.audit.config.AuditableEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "eje")
@NoArgsConstructor
@AllArgsConstructor
public class Eje extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "eje_pk")
    private Long ejePk;

    @Column(name = "x_nombre")
    private String xnombre;

    @Column(name = "x_resumen")
    private String xresumen;

}