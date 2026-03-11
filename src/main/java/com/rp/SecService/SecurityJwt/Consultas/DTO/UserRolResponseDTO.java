package com.rp.SecService.SecurityJwt.Consultas.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRolResponseDTO {
    private Integer idUserRol;
    private String userName;
    private String rolName;
    private Integer idUser;
     private String email;
    private Integer idRol;
}