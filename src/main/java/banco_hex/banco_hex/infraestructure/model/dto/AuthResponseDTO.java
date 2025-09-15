package banco_hex.banco_hex.infraestructure.model.dto;

import lombok.Data;

@Data
public class AuthResponseDTO {

    private String token;
    private String xnombre;
    private String xapellido;

    private String role;

}
