package com.sistema.authapi.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@RequiredArgsConstructor
public class SegurancaConfig {

    private final JwtFiltro jwtFiltro;
    private final CorsConfigurationSource corsConfigurationSource;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        // ✅ CORS preflight (obrigatório)
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // PÚBLICAS
                        .requestMatchers("/auth/cadastrar").permitAll()
                        .requestMatchers("/auth/login").permitAll()
                        .requestMatchers("/auth/ativar").permitAll()
                        .requestMatchers(HttpMethod.POST, "/usuarios").permitAll()

                        // ✅ completar cadastro sem token
                        .requestMatchers(HttpMethod.GET, "/usuarios/por-email").permitAll()
                        .requestMatchers(HttpMethod.PATCH, "/usuarios/*/completar").permitAll()

                        // gate offline
                        .requestMatchers(HttpMethod.POST, "/usuarios/offline/**").hasAnyRole("ADMIN","PORTEIRO")

                        // swagger
                        .requestMatchers("/v3/api-docs/**").permitAll()
                        .requestMatchers("/swagger-ui/**").permitAll()
                        .requestMatchers("/swagger-ui.html").permitAll()
                        .requestMatchers("/swagger-resources/**").permitAll()
                        .requestMatchers("/webjars/**").permitAll()

                        // restante protegido
                        .requestMatchers(HttpMethod.GET, "/usuarios/**").authenticated()
                        .requestMatchers(HttpMethod.PATCH, "/usuarios/**").authenticated()
                        .anyRequest().authenticated()
                )

                .addFilterBefore(jwtFiltro, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
