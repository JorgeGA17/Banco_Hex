package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.MiembroRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.MiembroResponseDTO;

import java.util.List;

public interface MiembroServicePort {
    List<MiembroResponseDTO> getAllMiembros();
    MiembroResponseDTO getMiembroById(Long miembroPk);
    MiembroResponseDTO createMiembro (MiembroRequestDTO miembroRequestDTO);
    MiembroResponseDTO updateMiembro(Long miembroPk, MiembroRequestDTO miembroRequestDTO);
    void deleteMiembro(Long miembroPk);

}
