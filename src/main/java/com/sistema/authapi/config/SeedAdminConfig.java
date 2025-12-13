package com.sistema.authapi.config;

import com.sistema.authapi.entity.Perfil;
import com.sistema.authapi.entity.Usuario;
import com.sistema.authapi.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class SeedAdminConfig {

    @Bean
    CommandLineRunner seedUsuariosPadrao(UsuarioRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (!repo.existsByEmail("admin@admin.com")) {
                Usuario admin = new Usuario("Admin", "admin@admin.com", encoder.encode("admin123"));
                admin.setPerfil(Perfil.ADMIN);
                repo.save(admin);
            }

            if (!repo.existsByEmail("porteiro@admin.com")) {
                Usuario porteiro = new Usuario("Porteiro", "porteiro@admin.com", encoder.encode("porteiro123"));
                porteiro.setPerfil(Perfil.PORTEIRO);
                repo.save(porteiro);
            }
        };
    }
}
