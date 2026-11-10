
package br.edu.unoesc.koda.config;

import jakarta.servlet.DispatcherType;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Classe responsavel pela configuracao de seguranca
 * da API da plataforma de jogos digitais KODA.
 *
 * <p>Define as regras de autenticacao e autorizacao
 * dos usuarios que acessam os endpoints REST.</p>
 *
 * <p>A plataforma utiliza tokens JWT para identificar
 * usuarios autenticados e seus perfis de acesso.</p>
 *
 * <p>Existem dois perfis principais:</p>
 *
 * <ul>
 *   <li>CLIENTE: pode comprar jogos, realizar
 *       pagamentos simulados e consultar
 *       sua biblioteca e seus pedidos;</li>
 *   <li>ADMIN: pode acessar as rotas
 *       administrativas da plataforma.</li>
 * </ul>
 *
 * <p>As rotas de consulta ao catalogo, cadastro
 * e login sao publicas.</p>
 *
 * <p>As demais rotas exigem as permissoes definidas
 * nesta classe ou permanecem bloqueadas.</p>
 */
@Configuration
public class SecurityConfig {

    /**
     * Construtor padrao da configuracao de seguranca.
     *
     * Permite que o Spring crie a instancia
     * responsavel pelas configuracoes de seguranca.
     */
    public SecurityConfig() {
    }

    /**
     * Configura a conversao das informacoes
     * de perfil presentes nos tokens JWT.
     *
     * <p>O perfil do usuario e recuperado
     * do claim denominado "perfil".</p>
     *
     * <p>O Spring Security utiliza o prefixo
     * ROLE_ para representar as autoridades.</p>
     *
     * <p>Dessa forma:</p>
     *
     * <ul>
     *   <li>CLIENTE torna-se ROLE_CLIENTE;</li>
     *   <li>ADMIN torna-se ROLE_ADMIN.</li>
     * </ul>
     *
     * <p>Essas autoridades sao utilizadas
     * nas regras de autorizacao da API.</p>
     *
     * @return conversor responsavel por transformar
     *         o perfil do JWT em autoridade
     *         reconhecida pelo Spring Security
     */
    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {

        JwtGrantedAuthoritiesConverter authorities =
                new JwtGrantedAuthoritiesConverter();

        authorities.setAuthoritiesClaimName("perfil");
        authorities.setAuthorityPrefix("ROLE_");

        JwtAuthenticationConverter converter =
                new JwtAuthenticationConverter();

        converter.setJwtGrantedAuthoritiesConverter(
                authorities
        );

        return converter;
    }

    /**
     * Define as regras de seguranca HTTP
     * utilizadas pela API KODA.
     *
     * <p>Configura a aplicacao para utilizar
     * autenticacao sem sessao no servidor,
     * por meio de tokens JWT.</p>
     *
     * <p>Desabilita o formulario tradicional
     * de login, a autenticacao HTTP Basic
     * e a protecao CSRF nesta API stateless.</p>
     *
     * <p>Define as seguintes permissoes:</p>
     *
     * <ul>
     *   <li>GET /api/health:
     *       acesso publico;</li>
     *   <li>GET /api/jogos:
     *       acesso publico;</li>
     *   <li>GET /api/jogos/{id}:
     *       acesso publico;</li>
     *   <li>POST /api/usuarios:
     *       cadastro publico;</li>
     *   <li>POST /api/usuarios/login:
     *       autenticacao publica;</li>
     *   <li>GET /api/usuarios/me:
     *       CLIENTE ou ADMIN;</li>
     *   <li>GET /api/biblioteca:
     *       somente CLIENTE;</li>
     *   <li>GET /api/pedidos:
     *       somente CLIENTE;</li>
     *   <li>POST /api/pedidos:
     *       somente CLIENTE;</li>
     *   <li>POST /api/pedidos/{pedidoId}/pagamento:
     *       somente CLIENTE;</li>
     *   <li>/api/admin/**:
     *       somente ADMIN.</li>
     * </ul>
     *
     * <p>Todas as demais requisicoes sao
     * bloqueadas por padrao.</p>
     *
     * <p>Os tokens JWT sao validados pelo
     * Spring Security antes do acesso
     * aos endpoints protegidos.</p>
     *
     * @param http objeto utilizado para configurar
     *             a seguranca das requisicoes HTTP
     * @return cadeia de filtros de seguranca
     *         configurada para a API KODA
     * @throws Exception quando ocorrer uma falha
     *         na configuracao da seguranca
     */
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session -> session
                .sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )

            .formLogin(form -> form.disable())

            .httpBasic(basic -> basic.disable())

            .authorizeHttpRequests(auth -> auth

                // Permitir o tratamento interno de erros (por exemplo, 404 de recurso estatico).
                // Nao concede acesso a endpoints protegidos nas requisicoes normais.
                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()

                // Link temporario do QR aberto pelo celular, sem JWT.
                // O POST de confirmacao exige token secreto aleatorio, de uso unico.
                .requestMatchers(HttpMethod.GET, "/pix-demo/*").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/pix-demo/*/confirmar").permitAll()

                // Catalogo e verificacao publica da API
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/health",
                    "/api/jogos",
                    "/api/jogos/*"
                ).permitAll()

                // Interface React compilada servida pelo Spring Boot em localhost:8080
                // Somente recursos estaticos publicos (sem liberar rotas de API protegidas).
                .requestMatchers(
                    HttpMethod.GET,
                    "/",
                    "/index.html",
                    "/assets/**",
                    "/capas/**",
                    "/*.png",
                    "/*.jpg",
                    "/*.jpeg",
                    "/*.webp",
                    "/*.svg",
                    "/*.ico"
                ).permitAll()

                // Cadastro de clientes e login
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/usuarios",
                    "/api/usuarios/login"
                ).permitAll()

                // Identidade de clientes e administradores
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/usuarios/me"
                ).hasAnyRole("CLIENTE", "ADMIN")

                // Alteracao do proprio nome e apelido para CLIENTE e ADMIN
                .requestMatchers(
                    HttpMethod.PATCH,
                    "/api/usuarios/me"
                ).hasAnyRole("CLIENTE", "ADMIN")

                // Biblioteca do cliente autenticado
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/biblioteca"
                ).hasRole("CLIENTE")

                // Historico de pedidos do cliente
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/pedidos"
                ).hasRole("CLIENTE")

                // Criacao de novos pedidos
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/pedidos"
                ).hasRole("CLIENTE")

                // Pagamentos simulados dos pedidos
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/pedidos/*/pagamento"
                ).hasRole("CLIENTE")

                // Emissao e acompanhamento do QR somente pelo dono do pedido.
                .requestMatchers(HttpMethod.POST, "/api/pedidos/*/pix-demo").hasRole("CLIENTE")
                .requestMatchers(HttpMethod.GET, "/api/pedidos/*/pix-demo/*").hasRole("CLIENTE")

                // Cancelamento simulado de pedido ainda ABERTO, pelo titular.
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/pedidos/*/cancelar"
                ).hasRole("CLIENTE")

                // Area exclusiva dos administradores
                .requestMatchers("/api/admin/**")
                .hasRole("ADMIN")

                // Bloqueio das demais requisicoes
                .anyRequest().denyAll()
            )

            .oauth2ResourceServer(oauth2 -> oauth2
                .jwt(jwt -> jwt
                    .jwtAuthenticationConverter(
                        jwtAuthenticationConverter()
                    )
                )
            );

        return http.build();
    }
}
