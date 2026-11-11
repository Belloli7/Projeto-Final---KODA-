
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

/** Controla autenticação JWT e permissões CLIENTE/ADMIN. */
@Configuration
public class SecurityConfig {

    public SecurityConfig() {
    }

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

    /** Restringe as rotas por perfil e nega operações não autorizadas. */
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

                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()

                .requestMatchers(
                    HttpMethod.GET,
                    "/api/health",
                    "/api/jogos",
                    "/api/jogos/*"
                ).permitAll()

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

                .requestMatchers(
                    HttpMethod.POST,
                    "/api/usuarios",
                    "/api/usuarios/login"
                ).permitAll()

                .requestMatchers(
                    HttpMethod.GET,
                    "/api/usuarios/me"
                ).hasAnyRole("CLIENTE", "ADMIN")

                .requestMatchers(
                    HttpMethod.PATCH,
                    "/api/usuarios/me"
                ).hasAnyRole("CLIENTE", "ADMIN")

                .requestMatchers(
                    HttpMethod.GET,
                    "/api/biblioteca"
                ).hasRole("CLIENTE")

                .requestMatchers(
                    HttpMethod.GET,
                    "/api/pedidos"
                ).hasRole("CLIENTE")

                .requestMatchers(
                    HttpMethod.POST,
                    "/api/pedidos"
                ).hasRole("CLIENTE")

                .requestMatchers(
                    HttpMethod.POST,
                    "/api/pedidos/*/pagamento"
                ).hasRole("CLIENTE")

                .requestMatchers(
                    HttpMethod.POST,
                    "/api/pedidos/*/cancelar"
                ).hasRole("CLIENTE")

                .requestMatchers("/api/admin/**")
                .hasRole("ADMIN")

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
