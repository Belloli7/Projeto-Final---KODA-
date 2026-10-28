
package br.edu.unoesc.koda.service;

import java.time.Instant;

import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.stereotype.Service;

/**
 * Servico responsavel pela geracao de tokens JWT
 * para autenticacao dos usuarios da plataforma KODA.
 *
 * Utiliza o componente JwtEncoder do Spring Security
 * para gerar tokens assinados digitalmente.
 *
 * Os tokens permitem identificar os usuarios
 * autenticados e seus respectivos perfis de acesso.
 *
 * Cada token contem o identificador do usuario,
 * o perfil CLIENTE ou ADMIN, a data de emissao
 * e o prazo de expiracao.
 *
 * Os tokens sao assinados utilizando
 * o algoritmo HMAC SHA-256 (HS256).
 */
@Service
public class JwtService {

    private final JwtEncoder encoder;

    /**
     * Inicializa o servico de geracao de tokens JWT.
     *
     * O JwtEncoder e fornecido pelo Spring
     * por meio da injecao de dependencias.
     *
     * @param encoder componente responsavel
     *                pela assinatura dos tokens JWT
     */
    public JwtService(JwtEncoder encoder) {
        this.encoder = encoder;
    }

    /**
     * Gera um token JWT para um usuario autenticado.
     *
     * O token contem as seguintes informacoes:
     *
     * <ul>
     *   <li>Emissor identificado como KODA;</li>
     *   <li>Data e horario de emissao;</li>
     *   <li>Data e horario de expiracao;</li>
     *   <li>Identificador do usuario autenticado;</li>
     *   <li>Perfil de acesso CLIENTE ou ADMIN.</li>
     * </ul>
     *
     * O prazo de validade do token e de uma hora,
     * calculado a partir do momento da emissao.
     *
     * A assinatura utiliza o algoritmo HS256,
     * permitindo que o Spring Security verifique
     * a autenticidade do token nas requisicoes.
     *
     * O token e utilizado nas rotas protegidas
     * da API por meio do cabecalho Authorization
     * com o esquema Bearer.
     *
     * @param id identificador do usuario autenticado
     * @param perfil perfil de acesso do usuario
     *               (CLIENTE ou ADMIN)
     * @return token JWT assinado, em formato String
     */
    public String gerarToken(Long id, String perfil) {

        Instant agora = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
            .issuer("koda")
            .issuedAt(agora)
            .expiresAt(agora.plusSeconds(3600))
            .subject(id.toString())
            .claim("perfil", perfil)
            .build();

        JwsHeader header = JwsHeader
            .with(MacAlgorithm.HS256)
            .build();

        return encoder.encode(
            JwtEncoderParameters.from(header, claims)
        ).getTokenValue();
    }
}
