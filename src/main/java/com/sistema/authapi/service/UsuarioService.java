package com.sistema.authapi.service;

import com.sistema.authapi.dto.UsuarioCriacaoRequest;
import com.sistema.authapi.dto.UsuarioResponse;

public interface UsuarioService {

    UsuarioResponse criarUsuario(UsuarioCriacaoRequest request);

    void criarUsuarioOffline(UsuarioCriacaoRequest request);

    UsuarioResponse buscarPorId(Long id);

    UsuarioResponse completarCadastro(Long id, String nome, String senha);
}
