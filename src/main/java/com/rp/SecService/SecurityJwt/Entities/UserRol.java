package com.rp.SecService.SecurityJwt.Entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuario_rol", schema = "dev", uniqueConstraints = {
    @UniqueConstraint(name = "uq_usuario_rol", columnNames = {"id_usuario", "id_rol"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario_rol")
    private Integer idUsuarioRol;

    @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario") // <--- CAMBIADO: Antes decía id_user
    private User user;

    @ManyToOne
    @JoinColumn(name = "id_rol", referencedColumnName = "id_rol")
    private Rol rol;
}