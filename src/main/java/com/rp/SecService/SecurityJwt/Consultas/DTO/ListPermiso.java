package com.rp.SecService.SecurityJwt.Consultas.DTO;

import com.rp.SecService.SecurityJwt.Entities.Rol;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ListPermiso {
    private String name;
    private Boolean status;
    private Rol role;
}
