package banco_hex.banco_hex.domain.port.input;

import banco_hex.banco_hex.infraestructure.model.dto.AuthResponseDTO;
import banco_hex.banco_hex.infraestructure.model.dto.LoginDTO;
import banco_hex.banco_hex.infraestructure.model.dto.UserProfileDTO;
import banco_hex.banco_hex.infraestructure.model.dto.UserRegistrationDTO;

public interface UserServicePort
{
    UserProfileDTO registerSecretario(UserRegistrationDTO userRegistrationDTO);
    UserProfileDTO registerGeneral(UserRegistrationDTO userRegistrationDTO);
    UserProfileDTO registerAdmin(UserRegistrationDTO userRegistrationDTO);
    UserProfileDTO updateUser(long userPk, UserProfileDTO userProfileDTO);
    UserProfileDTO getUserById(long userPk);
    AuthResponseDTO login(LoginDTO loginDTO);
}
