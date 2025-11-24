package com.sistema.authapi.dto;

import lombok.Data;

@Data
public class UsuarioResponse {
    private Long id;
    private String nome;
    private String email;

    public UsuarioResponse(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }
}
