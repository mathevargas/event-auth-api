package com.sistema.authapi.controller;

import com.sistema.authapi.dto.UsuarioCriacaoRequest;
import com.sistema.authapi.dto.UsuarioCompletarRequest;
import com.sistema.authapi.dto.UsuarioResponse;
import com.sistema.authapi.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioResponse> criar(@RequestBody UsuarioCriacaoRequest request) {
        return ResponseEntity.ok(usuarioService.criarUsuario(request));
    }

    @PostMapping("/offline")
    public ResponseEntity<Void> cadastrarOffline(@RequestBody UsuarioCriacaoRequest request) {
        usuarioService.criarUsuarioOffline(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    @PatchMapping("/{id}/completar")
    public ResponseEntity<UsuarioResponse> completarCadastro(
            @PathVariable Long id,
            @RequestBody UsuarioCompletarRequest request
    ) {
        return ResponseEntity.ok(
                usuarioService.completarCadastro(
                        id,
                        request.getNome(),
                        request.getSenha()
                )
        );
    }
}
