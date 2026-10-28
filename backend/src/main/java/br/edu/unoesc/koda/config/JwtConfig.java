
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

/**
 * Classe responsavel pela configuracao dos
 * tokens JWT utilizados na plataforma KODA.
 *
 * <p>Configura os componentes necessarios para
 * gerar, assinar e validar tokens de autenticacao.</p>
 *
 * <p>Utiliza uma chave secreta compartilhada
 * e o algoritmo HMAC SHA-256 (HS256).</p>
 *
 * <p>A chave e obtida da variavel de ambiente
 * JWT_SECRET, evitando que seu valor seja
 * armazenado diretamente no codigo-fonte.</p>
 *
 * <p>O Spring Security utiliza os componentes
 * definidos nesta classe para proteger
 * as funcionalidades autenticadas da API.</p>
 */
@Configuration
public class JwtConfig {

    /**
     * Construtor padrao da classe de configuracao JWT.
     *
     * Permite a criacao da instancia de configuracao
     * pelo Spring Boot.
     */
    public JwtConfig() {
    }

    /**
     * Configura a chave secreta utilizada
     * na assinatura e validacao dos tokens JWT.
     *
     * <p>O segredo e recebido por meio da
     * propriedade JWT_SECRET.</p>
     *
     * <p>Seu valor deve estar codificado em Base64
     * e representar exatamente 32 bytes
     * apos a decodificacao.</p>
     *
     * <p>A chave e utilizada com o algoritmo
     * HmacSHA256 para proteger os tokens.</p>
     *
     * @param segredo chave secreta codificada
     *                em Base64, obtida da
     *                propriedade JWT_SECRET
     * @return chave secreta utilizada pelo
     *         sistema de autenticacao JWT
     * @throws IllegalArgumentException quando
     *         o segredo nao estiver em Base64 valido
     * @throws IllegalStateException quando
     *         a chave decodificada nao possuir
     *         exatamente 32 bytes
     */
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

    /**
     * Configura o componente responsavel
     * pela geracao e assinatura dos tokens JWT.
     *
     * <p>Utiliza NimbusJwtEncoder com a chave
     * secreta configurada para a plataforma.</p>
     *
     * <p>O JwtService utiliza esse componente
     * para gerar tokens apos a autenticacao
     * dos usuarios.</p>
     *
     * @param chave chave secreta utilizada
     *              na assinatura dos tokens
     * @return codificador JWT configurado
     *         para a plataforma KODA
     */
    @Bean
    public JwtEncoder jwtEncoder(SecretKey chave) {

        return new NimbusJwtEncoder(
            new ImmutableSecret<>(chave)
        );
    }

    /**
     * Configura o componente responsavel
     * pela validacao dos tokens JWT recebidos.
     *
     * <p>Utiliza NimbusJwtDecoder para verificar
     * a assinatura dos tokens com a chave secreta.</p>
     *
     * <p>O algoritmo de verificacao configurado
     * e HMAC SHA-256 (HS256).</p>
     *
     * <p>Esse componente e utilizado pelo
     * Spring Security nas requisicoes
     * aos endpoints protegidos da API.</p>
     *
     * @param chave chave secreta utilizada
     *              na verificacao da assinatura
     * @return decodificador JWT configurado
     *         com o algoritmo HS256
     */
    @Bean
    public JwtDecoder jwtDecoder(SecretKey chave) {

        return NimbusJwtDecoder
            .withSecretKey(chave)
            .macAlgorithm(MacAlgorithm.HS256)
            .build();
    }
}
