package banco_hex.banco_hex.infraestructure.adapter.controller;

import banco_hex.banco_hex.aplication.service.UserServiceImpl;
import banco_hex.banco_hex.infraestructure.model.dto.UserProfileDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user/profile")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class UserProfileController {

    private final UserServiceImpl userServicePort;


    //Actualizar el perfil de usuario
    @PutMapping("/{userPk}")
    public ResponseEntity<UserProfileDTO> updateProfile (@PathVariable Long userPk, @Valid @RequestBody UserProfileDTO userProfileDTO) {
        UserProfileDTO updateProfile =userServicePort.updateUser(userPk,userProfileDTO);
        return new ResponseEntity<>(updateProfile, HttpStatus.OK);

    }

    //obtener perfil de usuario por ID

    @GetMapping("/{userPk}")
    public ResponseEntity<UserProfileDTO> getProfile (@PathVariable Long userPk) {
        UserProfileDTO userProfile = userServicePort.getUserById(userPk);
        return new ResponseEntity<>(userProfile, HttpStatus.OK);
    }



}
