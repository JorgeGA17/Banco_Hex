package banco_hex.banco_hex.infraestructure.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresidenteResponseDTO {

    private Long presidentePk;

    // Campos para relaciones ManyToOne
    private Long periodoId;
    private String periodoNombre;

    private Long corteId;
    private String corteNombre;

    private Long personalId;
    private String personalNombre;



}
