package banco_hex.banco_hex.aplication.service;

import banco_hex.banco_hex.domain.entity.Personal;
import banco_hex.banco_hex.domain.entity.Role;
import banco_hex.banco_hex.domain.entity.User;
import banco_hex.banco_hex.domain.enums.ERole;
import banco_hex.banco_hex.domain.exception.ResourceNotFoundException;
import banco_hex.banco_hex.domain.port.input.UserServicePort;
import banco_hex.banco_hex.domain.port.output.PersonalPort;
import banco_hex.banco_hex.domain.port.output.RolePort;
import banco_hex.banco_hex.domain.port.output.UserPort;
import banco_hex.banco_hex.infraestructure.mapper.UserMapper;
import banco_hex.banco_hex.infraestructure.model.dto.AuthResponseDTO;
import banco_hex.banco_hex.infraestructure.model.dto.LoginDTO;
import banco_hex.banco_hex.infraestructure.model.dto.UserProfileDTO;
import banco_hex.banco_hex.infraestructure.model.dto.UserRegistrationDTO;
import banco_hex.banco_hex.infraestructure.security.TokenProvider;
import banco_hex.banco_hex.infraestructure.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static banco_hex.banco_hex.infraestructure.audit.config.JpaAuditingConfig.AuditContextUtils.*;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserServicePort {

    private final UserPort userPort;
    private final PersonalPort personalPort;
    private final RolePort rolePort;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenProvider tokenProvider;



    @Override
    public UserProfileDTO registerAdmin(UserRegistrationDTO userRegistrationDTO) {
        return registerUserWithRole(userRegistrationDTO, ERole.ADMIN);
    }

    @Override
    public UserProfileDTO registerSecretario(UserRegistrationDTO userRegistrationDTO) {
        return registerUserWithRole(userRegistrationDTO, ERole.SECRETARIO);
    }

    @Override
    public UserProfileDTO registerGeneral(UserRegistrationDTO userRegistrationDTO) {
        return registerUserWithRole(userRegistrationDTO, ERole.GENERAL);
    }

    @Override
    public UserProfileDTO updateUser(long userPk, UserProfileDTO userProfileDTO) {
        User user =userPort.findById(userPk)
                .orElseThrow(()-> new ResourceNotFoundException("Usuario no encontrado"));

        //verificar si el email existe o si hay usuario con nombre y apellido
        boolean existAsPersonal = personalPort.existsByXnombreAndXapellido(userProfileDTO.getXnombre(), userProfileDTO.getXapellido());

        if (existAsPersonal) {
            throw new IllegalArgumentException("Ya existe un usuario con ese nombre y apellido");
        }

        if (user.getPersonal() == null) {
            user.getPersonal().setXnombre(userProfileDTO.getXnombre());
            user.getPersonal().setXapellido(userProfileDTO.getXapellido());
        }


        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        user.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        user.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        user.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        user.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        User updateUser = userPort.save(user);

        return userMapper.toUserProfileDTO(updateUser);
    }

    @Override
    public AuthResponseDTO login(LoginDTO loginDTO) {
        // autenticacion de usuario con autenticationmanager
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDTO.getXcorreoInstitucional(), loginDTO.getPassword())
        );

        // una vez autenticado, el objeto de autenticacion contiene la informacion del usuario
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

        User user = userPrincipal.getUser();

        String token = tokenProvider.createAccessToken(authentication);
        AuthResponseDTO responseDTO = userMapper.toAuthResponseDTO(user, token);

        return responseDTO;
    }

    @Override
    public UserProfileDTO getUserById(long userPk) {
       User user = userPort.findById(userPk)
               .orElseThrow(()-> new ResourceNotFoundException("Usuario no encontrado"));
       return userMapper.toUserProfileDTO(user);
    }

    private UserProfileDTO registerUserWithRole(UserRegistrationDTO userRegistrationDTO, ERole roleEnum) {

        //verificar si el email existe o si hay usuario con nombre y apellido
        boolean existByXcorreoInstitucional = userPort.existsByXcorreoInstitucional(userRegistrationDTO.getXcorreoInstitucional());
        boolean existAsPersonal = personalPort.existsByXnombreAndXapellido(userRegistrationDTO.getXnombre(), userRegistrationDTO.getXapellido());

        if (existByXcorreoInstitucional) {
            throw new IllegalArgumentException("Ya existe un usuario con ese correo");
        }

        if (existAsPersonal) {
            throw new IllegalArgumentException("Ya existe un usuario con ese nombre y apellido");
        }

        Role role = rolePort.findByName(roleEnum)
                .orElseThrow(() -> new IllegalArgumentException("Error: Rol no existe"));

        userRegistrationDTO.setPassword(passwordEncoder.encode(userRegistrationDTO.getPassword()));

        User user = userMapper.toUserEntity(userRegistrationDTO);
        user.setRole(role);

        if (roleEnum == ERole.SECRETARIO) {
            Personal personal  = new Personal();
            personal.setXnombre(userRegistrationDTO.getXnombre());
            personal.setXapellido(userRegistrationDTO.getXapellido());
            personal.setNnumeroDocumento(userRegistrationDTO.getNnumeroDocumento());
            personal.setXocupacion(userRegistrationDTO.getXocupacion());
            personal.setXnombreCompleto(userRegistrationDTO.getXnombre()+ " " + userRegistrationDTO.getXapellido());
            personal.setXcorreoInstitucional(userRegistrationDTO.getXcorreoInstitucional());

            personal.setUser(user);
            user.setPersonal(personal);

        } else if (roleEnum == ERole.GENERAL) {
            Personal personal  = new Personal();
            personal.setXnombre(userRegistrationDTO.getXnombre());
            personal.setXapellido(userRegistrationDTO.getXapellido());
            personal.setNnumeroDocumento(userRegistrationDTO.getNnumeroDocumento());
            personal.setXocupacion(userRegistrationDTO.getXocupacion());
            personal.setXnombreCompleto(userRegistrationDTO.getXnombre()+ " " + userRegistrationDTO.getXapellido());
            personal.setXcorreoInstitucional(userRegistrationDTO.getXcorreoInstitucional());
            personal.setUser(user);
            user.setPersonal(personal);
        }
        else if (roleEnum == ERole.ADMIN) {
            Personal personal  = new Personal();
            personal.setXnombre(userRegistrationDTO.getXnombre());
            personal.setXapellido(userRegistrationDTO.getXapellido());
            personal.setNnumeroDocumento(userRegistrationDTO.getNnumeroDocumento());
            personal.setXocupacion(userRegistrationDTO.getXocupacion());
            personal.setXnombreCompleto(userRegistrationDTO.getXnombre()+ " " + userRegistrationDTO.getXapellido());
            personal.setXcorreoInstitucional(userRegistrationDTO.getXcorreoInstitucional());
            personal.setUser(user);
            user.setPersonal(personal);
        }

        // Llenar los campos de auditoría que requieren información del contexto de la solicitud
        user.setCAudUidred("usuario_red_ejemplo"); // Aquí deberías obtenerlo del contexto o DTO
        user.setCAudPc(getClientHostname()); // Obtiene el nombre del host (del servidor o del proxy, no cliente)
        user.setNAudIp(getClientIpAddress()); // Obtiene la IP del cliente (si está detrás de proxy X-Forwarded-For)
        user.setCAudMcaddr(getClientMacAddress()); // Muy difícil de obtener del cliente de forma fiable

        User savedUser = userPort.save(user);
        return userMapper.toUserProfileDTO(savedUser);
    }
}
