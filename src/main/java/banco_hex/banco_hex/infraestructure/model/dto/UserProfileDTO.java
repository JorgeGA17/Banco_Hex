package banco_hex.banco_hex.infraestructure.model.dto;

import banco_hex.banco_hex.domain.enums.ERole;
import lombok.Data;

@Data
public class UserProfileDTO {

    private Long userPk;

    private String xnombre;
    private String xapellido;

    private String xcorreoInstitucional;
    private ERole role;
}
