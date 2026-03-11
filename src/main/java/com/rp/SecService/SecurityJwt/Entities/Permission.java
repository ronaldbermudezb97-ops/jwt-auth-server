package com.rp.SecService.SecurityJwt.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "permiso", schema = "dev")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_permiso")
    private Integer idPermission;

    @Column(name = "nombre", nullable = false, length = 50)
    private String name;

    @Column(name = "estado")
    private Boolean status = true;

    @ManyToOne(fetch = FetchType.EAGER) // Cambiado a EAGER para ver los roles al cargar permisos si lo necesitas
    @JoinColumn(name = "id_rol", foreignKey = @ForeignKey(name = "fk_permiso_rol"))
    private Rol rol;
}