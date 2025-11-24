package com.sistema.authapi.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErroResposta {
    private String mensagem;
    private int status;
    private String caminho;
}
