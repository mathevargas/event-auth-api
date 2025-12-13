package com.sistema.authapi.service;

import com.sistema.authapi.dto.UsuarioCriacaoRequest;
import com.sistema.authapi.dto.UsuarioResponse;

import java.util.List;

public interface UsuarioService {

    UsuarioResponse criarUsuario(UsuarioCriacaoRequest request);

    // ✅ usado na sincronização (portaria offline -> servidor)
    UsuarioResponse criarUsuarioOffline(UsuarioCriacaoRequest request);

    // ✅ usado na sincronização em lote
    List<UsuarioResponse> criarUsuariosOffline(List<UsuarioCriacaoRequest> requests);

    // ✅ usado pelo portal (detalhes, etc.)
    UsuarioResponse buscarPorId(Long id);

    // ✅ usado no completar cadastro pelo portal
    UsuarioResponse completarCadastro(Long id, String nome, String senha);

    // ✅ usado pela portaria para puxar usuários do servidor (listagem)
    List<UsuarioResponse> listarTodos();

    // ✅ usado no fluxo "completar cadastro" (buscar ID pelo e-mail)
    UsuarioResponse buscarPorEmail(String email);
}
