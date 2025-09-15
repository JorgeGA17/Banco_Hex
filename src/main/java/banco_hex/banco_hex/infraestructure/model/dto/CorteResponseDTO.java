package banco_hex.banco_hex.infraestructure.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CorteResponseDTO {

    private Long cortePk;
    private String xnombre;
    private String xnombreCorto;


}
