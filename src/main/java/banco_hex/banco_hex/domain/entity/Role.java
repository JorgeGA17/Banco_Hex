package banco_hex.banco_hex.domain.entity;

import banco_hex.banco_hex.domain.enums.ERole;
import banco_hex.banco_hex.infraestructure.audit.config.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "roles")
public class Role extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_pk")
    private Long rolePk;

    @Enumerated(EnumType.STRING)
    @Column(name = "name", nullable = false, unique = true)
    private ERole name;
}
