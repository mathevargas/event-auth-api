package com.sistema.authapi.controller;

import com.sistema.authapi.dto.UsuarioCompletarRequest;
import com.sistema.authapi.dto.UsuarioCriacaoRequest;
import com.sistema.authapi.dto.UsuarioResponse;
import com.sistema.authapi.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    // =========================
    // CREATE
    // =========================
    @PostMapping
    public ResponseEntity<UsuarioResponse> criar(@RequestBody UsuarioCriacaoRequest request) {
        log.info("POST /usuarios | email={}", request != null ? request.getEmail() : null);
        return ResponseEntity.ok(usuarioService.criarUsuario(request));
    }

    @PostMapping("/offline")
    public ResponseEntity<UsuarioResponse> cadastrarOffline(@RequestBody UsuarioCriacaoRequest request) {
        log.info("POST /usuarios/offline | email={}", request != null ? request.getEmail() : null);
        return ResponseEntity.ok(usuarioService.criarUsuarioOffline(request));
    }

    @PostMapping("/offline/lote")
    public ResponseEntity<List<UsuarioResponse>> cadastrarOfflineLote(@RequestBody List<UsuarioCriacaoRequest> requests) {
        int size = (requests == null) ? 0 : requests.size();
        log.info("POST /usuarios/offline/lote | qtd={}", size);
        return ResponseEntity.ok(usuarioService.criarUsuariosOffline(requests));
    }

    // =========================
    // READ (LIST)
    // =========================
    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listar() {
        log.info("GET /usuarios");
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    // compatibilidade com chamadas do portal (não quebrar)
    @GetMapping("/listar")
    public ResponseEntity<List<UsuarioResponse>> listarAlias() {
        log.info("GET /usuarios/listar");
        return listar();
    }

    @GetMapping("/todos")
    public ResponseEntity<List<UsuarioResponse>> todosAlias() {
        log.info("GET /usuarios/todos");
        return listar();
    }

    // usado pelo portal no completar cadastro
    @GetMapping("/por-email")
    public ResponseEntity<UsuarioResponse> buscarPorEmail(@RequestParam("email") String email) {
        log.info("GET /usuarios/por-email | email={}", email);
        return ResponseEntity.ok(usuarioService.buscarPorEmail(email));
    }

    // =========================
    // READ (BY ID) - só números (evita pegar /listar, /todos)
    // =========================
    @GetMapping("/{id:\\d+}")
    public ResponseEntity<UsuarioResponse> buscar(@PathVariable Long id) {
        log.info("GET /usuarios/{} ", id);
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    // =========================
    // UPDATE
    // =========================
    @PatchMapping("/{id:\\d+}/completar")
    public ResponseEntity<UsuarioResponse> completarCadastro(
            @PathVariable Long id,
            @RequestBody UsuarioCompletarRequest request
    ) {
        log.info("PATCH /usuarios/{}/completar", id);
        return ResponseEntity.ok(
                usuarioService.completarCadastro(
                        id,
                        request.getNome(),
                        request.getSenha()
                )
        );
    }
}
