package banco_hex.banco_hex.infraestructure.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComisionRequestDTO {
    private String xdescripcion;

    @NotNull(message = "ID de la corte es requerido")
    @Positive(message = "El ID de la corte debe ser un número positivo")
    private Long corteId;

    @NotNull(message = "ID de la corte es requerido")
    @Positive(message = "El ID de la corte debe ser un número positivo")
    private Long periodoId;

}
