package com.rp.SecService.SecurityJwt.config;

import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import com.rp.SecService.SecurityJwt.config.keyConfig.RsaKeysConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.resource.OAuth2ResourceServerConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Autowired
    private RsaKeysConfig rsaKeysConfig;
  

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/token").permitAll()
                .requestMatchers("/api/v1/user/saveUser").permitAll() // Registro abierto
                    .anyRequest().authenticated()
                
                )
                
                
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
               
                .oauth2ResourceServer(OAuth2ResourceServerConfigurer::jwt)
                .httpBasic(Customizer.withDefaults())
                .build();
    }

    /**
     * Configura el decodificador de JWT.
     * Se encarga de validar la autenticidad de los tokens que envían los clientes
     * utilizando la Clave Pública. Si el token fue manipulado o la firma no coincide,
     * la petición será rechazada automáticamente.
     */
    @Bean
    JwtDecoder jwtDecoder(){
    return NimbusJwtDecoder
    .withPublicKey(rsaKeysConfig.publicKey())
    .build();
    }

    /**
     * Configura el codificador de JWT.
     * Es la herramienta encargada de "fabricar" y firmar los nuevos tokens.
     * Utiliza un conjunto de llaves (JWK) que incluye la Clave Privada para poner
     * una firma digital única e inviolable a cada token generado.
     */
    @Bean
    JwtEncoder jwtEncoder(){
        JWK jwk = new RSAKey
        .Builder(rsaKeysConfig.publicKey())
        .privateKey(rsaKeysConfig.privateKey())
        .build();
        JWKSource<SecurityContext> jwkSource = new ImmutableJWKSet<>(new JWKSet(jwk));
        return new NimbusJwtEncoder(jwkSource);
    }
}