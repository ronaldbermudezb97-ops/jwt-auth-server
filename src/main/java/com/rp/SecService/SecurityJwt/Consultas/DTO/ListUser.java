package com.rp.SecService.SecurityJwt.Consultas.DTO;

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
public class ListUser {
     private Integer idUser;
     private String name;
    private String email;
}
