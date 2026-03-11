package com.rp.SecService.SecurityJwt.Entities;

import java.util.Set;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "usuario", schema = "dev") 
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario") // Sin comillas escapadas
    private Integer idUser;

    @Column(name = "nombre", nullable = false, length = 100)
    private String name;

    @Column(name = "correo", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "contrasena", nullable = false, length = 255)
    private String password;

    @Column(name = "estado")
    private Boolean status = true;
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private Set<UserRol> userRoles;
    
}