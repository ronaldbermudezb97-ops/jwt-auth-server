package com.rp.SecService.SecurityJwt.Consultas.DTO;


import lombok.Data;

@Data
public class LoginRequest {
    public String grantType;
    public String username;
    public String password;
    public boolean withRefreshToken;
    public String refreshToken;
}