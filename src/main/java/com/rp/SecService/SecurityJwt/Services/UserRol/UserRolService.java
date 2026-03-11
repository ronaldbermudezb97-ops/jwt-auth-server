package com.rp.SecService.SecurityJwt.Services.UserRol;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rp.SecService.SecurityJwt.Consultas.DTO.UserRolResponseDTO;
import com.rp.SecService.SecurityJwt.Entities.Rol;
import com.rp.SecService.SecurityJwt.Entities.User;
import com.rp.SecService.SecurityJwt.Entities.UserRol;
import com.rp.SecService.SecurityJwt.Repository.Rol.RolRespository;
import com.rp.SecService.SecurityJwt.Repository.RolUser.RolUserRepository;
import com.rp.SecService.SecurityJwt.Repository.User.UserRepository;
@Service
public class UserRolService {
    

     
    
    private final RolUserRepository rolUserRepository;
    private final UserRepository userRepository;
    private final RolRespository rolRepository;

    public UserRolService(RolUserRepository rolUserRepository, 
                          UserRepository userRepository, 
                          RolRespository rolRepository) {
        this.rolUserRepository = rolUserRepository;
        this.userRepository = userRepository;
        this.rolRepository = rolRepository;
    }

    @Transactional
    public void asignarRol(Integer idUsuario, Integer idRol) {
        User user = userRepository.findById(idUsuario.longValue())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            
        Rol rol = rolRepository.findById(idRol)
            .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        UserRol userRol = UserRol.builder()
                .user(user)
                .rol(rol)
                .build();

        rolUserRepository.save(userRol);
    }

    public List<UserRolResponseDTO> listarUsuariosConRoles() {
    return rolUserRepository.findAll().stream()
            .map(ur -> UserRolResponseDTO.builder()
                    .idUserRol(ur.getIdUsuarioRol())
                    .idUser(ur.getUser().getIdUser())
                    .userName(ur.getUser().getName())

                    .email(ur.getUser().getEmail())
                    .idRol(ur.getRol().getIdRol())
                    .rolName(ur.getRol().getName())
                    .build())
            .toList();
}
}
 