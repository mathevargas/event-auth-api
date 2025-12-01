package com.sistema.authapi.dto;

import lombok.Data;

@Data
public class UsuarioCompletarRequest {
    private String nome;
    private String senha;
}
