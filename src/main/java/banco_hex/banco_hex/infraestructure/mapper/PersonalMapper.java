package banco_hex.banco_hex.infraestructure.mapper;

import banco_hex.banco_hex.domain.entity.Personal;
import banco_hex.banco_hex.infraestructure.model.dto.PersonalRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PersonalResponseDTO;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class PersonalMapper {

    private final ModelMapper modelMapper;

    @PostConstruct
    public void init() {

    }

    public Personal convertToEntity(PersonalRequestDTO personalRequestDTO) {
        return modelMapper.map(personalRequestDTO, Personal.class);
    }

    public PersonalResponseDTO convertToDTO(Personal personal) {
        return modelMapper.map(personal, PersonalResponseDTO.class);
    }

    public List<PersonalResponseDTO> convertToDTO(List<Personal> personas) {

        return personas.stream()
                .map(this::convertToDTO)
                .toList();
    }
}
