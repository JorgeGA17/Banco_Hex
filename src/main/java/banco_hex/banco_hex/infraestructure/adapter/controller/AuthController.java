package banco_hex.banco_hex.infraestructure.adapter.controller;

import banco_hex.banco_hex.domain.port.input.UserServicePort;
import banco_hex.banco_hex.infraestructure.model.dto.AuthResponseDTO;
import banco_hex.banco_hex.infraestructure.model.dto.LoginDTO;
import banco_hex.banco_hex.infraestructure.model.dto.UserProfileDTO;
import banco_hex.banco_hex.infraestructure.model.dto.UserRegistrationDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserServicePort userServicePort; //

    //Registrar ADMIN
    @RequestMapping("/register/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserProfileDTO> registerAdmin (@Valid @RequestBody UserRegistrationDTO userRegistrationDTO) {
        UserProfileDTO userProfileDTO = userServicePort.registerAdmin(userRegistrationDTO);
        return new ResponseEntity<>(userProfileDTO, HttpStatus.CREATED);
    }

    //Registrar Secretario
    @RequestMapping("/register/secretario")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserProfileDTO> registerSecretario (@Valid @RequestBody UserRegistrationDTO userRegistrationDTO) {
        UserProfileDTO userProfileDTO =userServicePort.registerSecretario(userRegistrationDTO);
        return new ResponseEntity<>(userProfileDTO, HttpStatus.CREATED);
    }

    //Registrar General
    @RequestMapping("/register/general")
    public ResponseEntity<UserProfileDTO> registerGeneral (@Valid @RequestBody UserRegistrationDTO userRegistrationDTO) {
        UserProfileDTO userProfileDTO = userServicePort.registerGeneral(userRegistrationDTO);
        return new ResponseEntity<>(userProfileDTO, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO>login (@Valid @RequestBody LoginDTO loginDTO) {
        AuthResponseDTO authResponseDTO = userServicePort.login(loginDTO);
        return new ResponseEntity<>(authResponseDTO, HttpStatus.OK);
    }
}