
package br.edu.unoesc.koda.config;

import java.util.Base64;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import com.nimbusds.jose.jwk.source.ImmutableSecret;

/** Configura a assinatura e a validação dos tokens JWT. */
@Configuration
public class JwtConfig {

    public JwtConfig() {
    }

    /** A chave JWT precisa atender ao tamanho mínimo de segurança. */
    @Bean
    public SecretKey jwtSecretKey(
            @Value("${JWT_SECRET}") String segredo) {

        byte[] bytes = Base64.getDecoder().decode(segredo);

        if (bytes.length != 32) {
            throw new IllegalStateException(
                "JWT_SECRET deve conter 32 bytes."
            );
        }

        return new SecretKeySpec(bytes, "HmacSHA256");
    }

    @Bean
    public JwtEncoder jwtEncoder(SecretKey chave) {

        return new NimbusJwtEncoder(
            new ImmutableSecret<>(chave)
        );
    }

    @Bean
    public JwtDecoder jwtDecoder(SecretKey chave) {

        return NimbusJwtDecoder
            .withSecretKey(chave)
            .macAlgorithm(MacAlgorithm.HS256)
            .build();
    }
}
