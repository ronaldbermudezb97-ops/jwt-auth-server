package com.rp.SecService.SecurityJwt.config.keyConfig;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Mapea las llaves criptográficas RSA definidas en el archivo de configuración.
 * El prefijo "rsa" indica que Spring buscará propiedades como 'rsa.public-key' 
 * y 'rsa.private-key' para cargar automáticamente las llaves en los objetos 
 * RSAPublicKey y RSAPrivateKey.
 */
@ConfigurationProperties(prefix = "rsa")
public record RsaKeysConfig(RSAPublicKey publicKey, RSAPrivateKey privateKey) {    
}
