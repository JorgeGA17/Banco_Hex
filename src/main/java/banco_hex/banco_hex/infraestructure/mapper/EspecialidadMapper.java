package banco_hex.banco_hex.infraestructure.mapper;

import banco_hex.banco_hex.domain.entity.Especialidad;
import banco_hex.banco_hex.infraestructure.model.dto.EspecialidadRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.EspecialidadResponseDTO;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class EspecialidadMapper {


        private final ModelMapper modelMapper;

        @PostConstruct
        public void init() {

        }

        public Especialidad convertToEntity(EspecialidadRequestDTO especialidadRequestDTO) {
            return modelMapper.map(especialidadRequestDTO, Especialidad.class);
        }

        public EspecialidadResponseDTO convertToDTO(Especialidad especialidad) {
            return modelMapper.map(especialidad, EspecialidadResponseDTO.class);
        }

        public List<EspecialidadResponseDTO> convertToDTO(List<Especialidad> especialidades) {

            return especialidades.stream()
                    .map(this::convertToDTO)
                    .toList();
        }

}
