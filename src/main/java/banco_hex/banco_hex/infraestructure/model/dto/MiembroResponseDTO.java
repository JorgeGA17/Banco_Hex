package banco_hex.banco_hex.infraestructure.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MiembroResponseDTO {
    private Long miembroPk;

    // Campos para relaciones ManyToOne
    private Long comisionId;
    private String comisionNombreCorte;

    private Long personalId;
    private String personalNombre;
    private String personalCorreo;

    private Long cargoId;
    private String cargoNombre;


}
