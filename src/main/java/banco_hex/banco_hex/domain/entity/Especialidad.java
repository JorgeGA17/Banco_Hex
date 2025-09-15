package banco_hex.banco_hex.domain.entity;

import banco_hex.banco_hex.infraestructure.audit.config.AuditableEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Entity
@Table(name = "especialidad")
@NoArgsConstructor
@AllArgsConstructor

public class Especialidad extends AuditableEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "especialidad_pk")
        private Long especialidadPk;

        @Column(name = "x_nombre")
        private String xnombre;



}
