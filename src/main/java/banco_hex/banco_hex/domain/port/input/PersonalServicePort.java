package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.PersonalRequestDTO;
import banco_hex.banco_hex.infraestructure.model.dto.PersonalResponseDTO;

import java.util.List;

public interface PersonalServicePort {
    List<PersonalResponseDTO> getAllPersonas();
    PersonalResponseDTO getPersonalById(Long personalPk);
    PersonalResponseDTO createPersonal(PersonalRequestDTO personalRequestDTO);
    PersonalResponseDTO updatePersonal(Long personalPk, PersonalRequestDTO personalRequestDTO);
    void deletePersonal(Long personalPk);
}
