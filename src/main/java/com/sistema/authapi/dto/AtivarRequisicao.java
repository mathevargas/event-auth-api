package com.sistema.authapi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AtivarRequisicao {
    private String email;
    private String nome;  // opcional
    private String senha; // obrigatória
}
