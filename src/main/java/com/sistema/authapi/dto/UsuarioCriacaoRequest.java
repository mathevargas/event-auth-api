package com.sistema.authapi.dto;

import lombok.Data;

@Data
public class UsuarioCriacaoRequest {
    private String nome;
    private String email;
    private String senha; // opcional (caso venha da Gate API)
}
