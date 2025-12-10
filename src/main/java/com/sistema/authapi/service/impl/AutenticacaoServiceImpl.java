package com.sistema.authapi.service.impl;

import com.sistema.authapi.dto.CadastroRequisicao;
import com.sistema.authapi.dto.CadastroResposta;
import com.sistema.authapi.dto.LoginRequisicao;
import com.sistema.authapi.dto.LoginResposta;
import com.sistema.authapi.entity.Usuario;
import com.sistema.authapi.exception.ApiException;
import com.sistema.authapi.repository.UsuarioRepository;
import com.sistema.authapi.security.JwtServico;
import com.sistema.authapi.service.AutenticacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;

@Service
@RequiredArgsConstructor
public class AutenticacaoServiceImpl implements AutenticacaoService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtServico jwtServico;

    @Override
    public CadastroResposta cadastrar(CadastroRequisicao requisicao) {

        if (usuarioRepository.existsByEmail(requisicao.getEmail())) {
            throw new ApiException("E-mail já está cadastrado.", HttpStatus.BAD_REQUEST);
        }

        // 🚨 Senha obrigatória somente no cadastro via Portal (/auth/cadastrar)
        if (requisicao.getSenha() == null || requisicao.getSenha().isBlank()) {
            throw new ApiException("Senha é obrigatória para este tipo de cadastro.", HttpStatus.BAD_REQUEST);
        }

        Usuario usuario = new Usuario(
                requisicao.getNome(),
                requisicao.getEmail(),
                passwordEncoder.encode(requisicao.getSenha())
        );

        usuarioRepository.save(usuario);

        return new CadastroResposta("Usuário criado com sucesso!");
    }

    @Override
    public LoginResposta login(LoginRequisicao requisicao) {

        var usuario = usuarioRepository.findByEmail(requisicao.getEmail())
                .orElseThrow(() -> new ApiException("Usuário não encontrado.", HttpStatus.UNAUTHORIZED));

        if (!passwordEncoder.matches(requisicao.getSenha(), usuario.getSenha())) {
            throw new ApiException("Senha incorreta.", HttpStatus.UNAUTHORIZED);
        }

        String token = jwtServico.gerarToken(usuario.getEmail());

        // AQUI ESTÁ A MUDANÇA: Retornar o objeto completo
        return new LoginResposta(
                token,
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail()
        );
    }
}
