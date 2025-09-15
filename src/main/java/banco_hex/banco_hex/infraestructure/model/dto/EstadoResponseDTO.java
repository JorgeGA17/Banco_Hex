package banco_hex.banco_hex.infraestructure.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class EstadoResponseDTO {
    private Long estadoPk;
    private String xnombre;
    private String xresumen;

}
