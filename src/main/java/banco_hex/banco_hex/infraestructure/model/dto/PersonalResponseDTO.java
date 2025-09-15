package banco_hex.banco_hex.infraestructure.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonalResponseDTO {

    private Long personalPk;

    private String nnumeroDocumento;
    private String xnombreCompleto;
    private String xnombre;
    private String xapellido;
    private String xocupacion;
    private String xcorreoInstitucional;
}

