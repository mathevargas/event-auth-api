package com.sistema.authapi.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ApiException extends RuntimeException {

    private final HttpStatus status;

    public ApiException(String mensagem, HttpStatus status) {
        super(mensagem);
        this.status = status;
    }

    // Caso você queira lançar só com mensagem (opcional)
    public ApiException(String mensagem) {
        super(mensagem);
        this.status = HttpStatus.BAD_REQUEST;
    }
}
