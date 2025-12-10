package com.sistema.authapi.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResposta {
    private String token;
    private Long id;       // Adicionado
    private String nome;   // Adicionado
    private String email;  // Adicionado
}
