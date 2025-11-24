package com.sistema.authapi.service.impl;

import com.sistema.authapi.dto.UsuarioCriacaoRequest;
import com.sistema.authapi.dto.UsuarioResponse;
import com.sistema.authapi.entity.Usuario;
import com.sistema.authapi.exception.ApiException;
import com.sistema.authapi.repository.UsuarioRepository;
import com.sistema.authapi.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UsuarioResponse criarUsuario(UsuarioCriacaoRequest request) {

        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new ApiException("E-mail já cadastrado.", HttpStatus.BAD_REQUEST);
        }

        // Cria com o construtor novo da entidade
        Usuario usuario = new Usuario(
                request.getNome(),
                request.getEmail(),
                passwordEncoder.encode(request.getSenha())
        );

        Usuario salvo = usuarioRepository.save(usuario);

        return new UsuarioResponse(
                salvo.getId(),
                salvo.getNome(),
                salvo.getEmail()
        );
    }

    @Override
    public UsuarioResponse buscarPorId(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ApiException("Usuário não encontrado.", HttpStatus.NOT_FOUND));

        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail()
        );
    }

    @Override
    public UsuarioResponse completarCadastro(Long id, String nome) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ApiException("Usuário não encontrado.", HttpStatus.NOT_FOUND));

        usuario.setNome(nome);

        Usuario atualizado = usuarioRepository.save(usuario);

        return new UsuarioResponse(
                atualizado.getId(),
                atualizado.getNome(),
                atualizado.getEmail()
        );
    }
}
