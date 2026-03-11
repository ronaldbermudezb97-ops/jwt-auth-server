package com.rp.SecService.SecurityJwt.controller.OAuth;


import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.web.bind.annotation.RestController;

import com.rp.SecService.SecurityJwt.Consultas.DTO.LoginRequest;
import com.rp.SecService.SecurityJwt.Services.OAuthServices.AuthService;



import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class OAuthController {
 private final AuthService authService;

    public OAuthController(AuthService authService) {
        this.authService = authService;
    }

   @PostMapping("/token")
    public ResponseEntity<Map<String, String>> generarToken(
            @RequestBody LoginRequest loginRequest) {
        
       
       Map<String, String> tokens = authService.authenticate(loginRequest);
            
        return ResponseEntity.ok(tokens);
    }
}
