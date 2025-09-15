package banco_hex.banco_hex.infraestructure.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ComisionResponseDTO {

    private Long comisionPk;
    private String xdescripcion;


    // Campos para relaciones ManyToOne
    private Long corteId;
    private String nombreCorte;
    private Long periodoId;
    private String nombrePeriodo;
}
