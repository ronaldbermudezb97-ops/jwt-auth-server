package com.rp.SecService.SecurityJwt.Entities;

import java.util.Set;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rol", schema = "dev") 
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol") 
    private Integer idRol;

    @Column(name = "nombre", nullable = false, unique = true, length = 50)
    private String name;
    @OneToMany(mappedBy = "rol", fetch = FetchType.LAZY)
    private Set<Permission> permisos;

}