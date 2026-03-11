package com.rp.SecService.SecurityJwt.Services.User;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rp.SecService.SecurityJwt.Consultas.DTO.ListUser;
import com.rp.SecService.SecurityJwt.Consultas.DTO.UserDto;
import com.rp.SecService.SecurityJwt.Entities.User;
import com.rp.SecService.SecurityJwt.Repository.User.UserRepository;

@Service
public class UserService {

    
    private final UserRepository userRepository;
private final PasswordEncoder passwordEncoder; 
    
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @Transactional
    public User guardarUsuario(User user) {
        try {
            // Validaciones
            if (user.getName() == null || user.getName().isBlank()) {
                throw new RuntimeException("El nombre no puede estar vacío");
            }
            if (user.getEmail() == null || user.getEmail().isBlank()) {
                throw new RuntimeException("El correo no puede estar vacío");
            }
            if (user.getPassword() == null || user.getPassword().isBlank()) {
                throw new RuntimeException("La contraseña no puede estar vacía");
            }

            // --- ESTA ES LA PARTE CLAVE ---
            // Ciframos la contraseña antes de guardar en la DB
            String passwordCifrada = passwordEncoder.encode(user.getPassword());
            user.setPassword(passwordCifrada); 
            // ------------------------------

            user.setStatus(true);

            return userRepository.save(user);

        } catch (Exception e) {
            System.err.println("Error al guardar usuario: " + e.getMessage());
            throw new RuntimeException("Error en la operación de guardado: " + e.getMessage());
        }
    }
    public List<
    ListUser> listarTodos() {
    return userRepository.findAll().stream()
            .map(user -> ListUser.builder()
             .idUser(user.getIdUser())
                    .name(user.getName())
                    .email(user.getEmail())
                    .build())
            .collect(Collectors.toList());
}
    
}
