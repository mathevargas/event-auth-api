package com.sistema.authapi.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CadastroRequisicao {
    private String nome;
    private String email;
    private String senha;
}
