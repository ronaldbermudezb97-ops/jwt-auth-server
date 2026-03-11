package com.rp.SecService.SecurityJwt.controller.User;

import com.rp.SecService.SecurityJwt.Consultas.DTO.ListPermiso;
import com.rp.SecService.SecurityJwt.Consultas.DTO.ListRol;
import com.rp.SecService.SecurityJwt.Consultas.DTO.ListUser;
import com.rp.SecService.SecurityJwt.Consultas.DTO.Response;
import com.rp.SecService.SecurityJwt.Consultas.DTO.UserDto;
import com.rp.SecService.SecurityJwt.Consultas.DTO.UserRol;
import com.rp.SecService.SecurityJwt.Consultas.DTO.UserRolResponseDTO;
import com.rp.SecService.SecurityJwt.Entities.User;
import com.rp.SecService.SecurityJwt.Services.Permission.PermissionServicie;
import com.rp.SecService.SecurityJwt.Services.Rol.RolService;
import com.rp.SecService.SecurityJwt.Services.User.UserService;
import com.rp.SecService.SecurityJwt.Services.UserRol.UserRolService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;
    private final RolService rolService;
    private final PermissionServicie permissionServicie;
    private final UserRolService userRolService;


    public UserController(
        UserService userService,
        RolService rolService,
        PermissionServicie permissionServicie,
        UserRolService userRolService
    
    ) {
        this.userService = userService;
        this.rolService =rolService;
        this.permissionServicie=permissionServicie;
        this.userRolService=userRolService;
    }

@PostMapping("/saveUser")

    public ResponseEntity<Response<UserDto>> save(@RequestBody User user) {
        User userSaved = userService.guardarUsuario(user);

        UserDto userDtoResult = UserDto.builder()
                .name(userSaved.getName())
                .email(userSaved.getEmail())
                .build();

        return ResponseEntity.ok(
            Response.of("Usuario guardado con éxito (ID oculto)", true, userDtoResult)
        );
    }
    @GetMapping("/ListUser")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_ADMIN')")
    public ResponseEntity<Response<List<ListUser>>> getAllUsers() {
        List<ListUser> users = userService.listarTodos();
        
        return ResponseEntity.ok(
            Response.of("Lista de usuarios recuperada con éxito", true, users)
        );
    }
     @GetMapping("/ListRol")
    @PreAuthorize("hasAuthority('SCOPE_USER')")
    public ResponseEntity<Response<List<ListRol>>> getAllRol() {
        List<ListRol> rol = rolService.listarTodos();
        
        return ResponseEntity.ok(
            Response.of("Lista de Roles recuperada con éxito", true, rol)
        );
    }
      @GetMapping("/ListPermiso")
    @PreAuthorize("hasAuthority('SCOPE_USER')")
    public ResponseEntity<Response<List<ListPermiso>>> getAllPermiso() {
        List<ListPermiso> permiso = permissionServicie.listarTodos();
        
        return ResponseEntity.ok(
            Response.of("Lista de Permisos recuperada con éxito", true, permiso)
        );
    }
    @PostMapping("/asignar")
    @PreAuthorize("hasAuthority('SCOPE_USER')") 
    public ResponseEntity<Response<String>> asignarRol(@RequestBody UserRol dto) {
        userRolService.asignarRol(dto.getIdUsuario(), dto.getIdRol());
        
        return ResponseEntity.ok(
            Response.of("Rol asignado con éxito al usuario", true, null)
        );
    }
    @GetMapping("/ListUserRoles")
@PreAuthorize("hasAuthority('SCOPE_USER')")
public ResponseEntity<Response<List<UserRolResponseDTO>>> getAllUserRoles() {
    List<UserRolResponseDTO> lista = userRolService.listarUsuariosConRoles();
    
    return ResponseEntity.ok(
        Response.of("Lista de usuarios con sus roles recuperada", true, lista)
    );
}

}