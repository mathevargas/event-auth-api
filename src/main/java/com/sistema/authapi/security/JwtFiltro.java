package com.sistema.authapi.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtFiltro extends OncePerRequestFilter {

    private final JwtServico jwtServico;

    public JwtFiltro(JwtServico jwtServico) {
        this.jwtServico = jwtServico;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();
        String method = request.getMethod();

        // cadastros normais (portal) não precisam token
        if (path.equals("/auth/cadastrar") && method.equalsIgnoreCase("POST")) {
            filterChain.doFilter(request, response);
            return;
        }

        // login também não precisa
        if (path.equals("/auth/login") && method.equalsIgnoreCase("POST")) {
            filterChain.doFilter(request, response);
            return;
        }

        // ativação/completar cadastro não precisa token
        if (path.equals("/auth/ativar") && method.equalsIgnoreCase("POST")) {
            filterChain.doFilter(request, response);
            return;
        }


        // *** SWAGGER LIBERADO ***
        // sem isso swagger quebra pq ele carrega HTML, JS, CSS e configs
        if (path.startsWith("/swagger-ui")
                || path.startsWith("/v3/api-docs")
                || path.equals("/swagger-ui.html")) {
            filterChain.doFilter(request, response);
            return;
        }

        // a partir daqui tudo precisa token
        String header = request.getHeader("Authorization");

        // se não mandou bearer, deixa seguir para o security bloquear
        if (header == null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // pega o token e valida
        String token = header.substring(7);
        String email = jwtServico.validarToken(token);
        String role = jwtServico.extrairRole(token);
        if (role == null || role.isBlank()) role = "USER";

        // token inválido ou expirado
        if (email == null) {
            filterChain.doFilter(request, response);
            return;
        }

        // aqui cria a autenticação no contexto
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(email, null,
                        List.of(new SimpleGrantedAuthority("ROLE_" + role))
                );

        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(auth);

        // segue request normalmente
        filterChain.doFilter(request, response);
    }
}