package com.sistema.authapi.service.impl;

import com.sistema.authapi.dto.UsuarioCriacaoRequest;
import com.sistema.authapi.dto.UsuarioResponse;
import com.sistema.authapi.entity.Perfil;
import com.sistema.authapi.entity.Usuario;
import com.sistema.authapi.exception.ApiException;
import com.sistema.authapi.repository.UsuarioRepository;
import com.sistema.authapi.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UsuarioResponse criarUsuario(UsuarioCriacaoRequest request) {
        log.info("UsuarioServiceImpl.criarUsuario email={}", request != null ? request.getEmail() : null);

        if (request == null || request.getEmail() == null || request.getEmail().isBlank()) {
            throw new ApiException("E-mail é obrigatório.", HttpStatus.BAD_REQUEST);
        }

        if (request.getSenha() == null || request.getSenha().isBlank()) {
            throw new ApiException("Senha é obrigatória para cadastro via Portal.", HttpStatus.BAD_REQUEST);
        }

        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new ApiException("E-mail já cadastrado.", HttpStatus.BAD_REQUEST);
        }

        Usuario usuario = new Usuario(
                request.getNome(),
                request.getEmail(),
                passwordEncoder.encode(request.getSenha())
        );
        usuario.setPerfil(Perfil.USER);

        Usuario salvo = usuarioRepository.save(usuario);

        return new UsuarioResponse(salvo.getId(), salvo.getNome(), salvo.getEmail());
    }

    @Override
    public UsuarioResponse criarUsuarioOffline(UsuarioCriacaoRequest request) {
        log.info("UsuarioServiceImpl.criarUsuarioOffline email={}", request != null ? request.getEmail() : null);

        if (request == null || request.getEmail() == null || request.getEmail().isBlank()) {
            throw new ApiException("E-mail é obrigatório", HttpStatus.BAD_REQUEST);
        }

        return usuarioRepository.findByEmail(request.getEmail())
                .map(u -> new UsuarioResponse(u.getId(), u.getNome(), u.getEmail()))
                .orElseGet(() -> {
                    Usuario usuario = new Usuario(
                            request.getNome(),
                            request.getEmail(),
                            null // sem senha até ativar
                    );
                    usuario.setPerfil(Perfil.USER);

                    Usuario salvo = usuarioRepository.save(usuario);
                    return new UsuarioResponse(salvo.getId(), salvo.getNome(), salvo.getEmail());
                });
    }

    @Override
    public List<UsuarioResponse> criarUsuariosOffline(List<UsuarioCriacaoRequest> requests) {
        log.info("UsuarioServiceImpl.criarUsuariosOffline qtd={}", requests != null ? requests.size() : 0);

        List<UsuarioResponse> out = new ArrayList<>();
        if (requests == null) return out;

        for (UsuarioCriacaoRequest r : requests) {
            if (r == null) continue;
            out.add(criarUsuarioOffline(r));
        }
        return out;
    }

    @Override
    public UsuarioResponse buscarPorId(Long id) {
        log.info("UsuarioServiceImpl.buscarPorId id={}", id);

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ApiException("Usuário não encontrado.", HttpStatus.NOT_FOUND));

        return new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getEmail());
    }

    @Override
    public UsuarioResponse completarCadastro(Long id, String nome, String senha) {
        log.info("UsuarioServiceImpl.completarCadastro id={} nomeInformado={} senhaInformada={}",
                id,
                (nome != null && !nome.isBlank()),
                (senha != null && !senha.isBlank())
        );

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ApiException("Usuário não encontrado.", HttpStatus.NOT_FOUND));

        if (nome != null && !nome.isBlank()) {
            usuario.setNome(nome);
        }

        if (senha != null && !senha.isBlank()) {

            if (usuario.getSenha() != null && !usuario.getSenha().isBlank()) {
                throw new ApiException(
                        "Usuário já possui senha. Use o endpoint de alteração de senha.",
                        HttpStatus.BAD_REQUEST
                );
            }

            usuario.setSenha(passwordEncoder.encode(senha));
        }

        Usuario atualizado = usuarioRepository.save(usuario);
        return new UsuarioResponse(atualizado.getId(), atualizado.getNome(), atualizado.getEmail());
    }

    // ✅ LISTAR TODOS (para Portaria puxar cadastros do Portal)
    @Override
    public List<UsuarioResponse> listarTodos() {
        log.info("UsuarioServiceImpl.listarTodos");

        List<Usuario> lista = usuarioRepository.findAll();
        List<UsuarioResponse> out = new ArrayList<>();

        for (Usuario u : lista) {
            out.add(new UsuarioResponse(u.getId(), u.getNome(), u.getEmail()));
        }

        log.info("UsuarioServiceImpl.listarTodos retorno={}", out.size());
        return out;
    }

    // ✅ BUSCAR POR EMAIL (para completar cadastro)
    @Override
    public UsuarioResponse buscarPorEmail(String email) {
        log.info("UsuarioServiceImpl.buscarPorEmail email={}", email);

        if (email == null || email.isBlank()) {
            throw new ApiException("E-mail é obrigatório.", HttpStatus.BAD_REQUEST);
        }

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException("Usuário não encontrado.", HttpStatus.NOT_FOUND));

        return new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getEmail());
    }
}
