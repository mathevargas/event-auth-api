package com.sistema.authapi.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErroResposta> tratarApiException(ApiException ex, HttpServletRequest req) {

        ErroResposta erro = new ErroResposta(
                ex.getMessage(),
                ex.getStatus().value(),
                req.getRequestURI()
        );

        return ResponseEntity.status(ex.getStatus()).body(erro);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResposta> tratarExcecaoGeral(Exception ex, HttpServletRequest req) {

        ErroResposta erro = new ErroResposta(
                "Erro interno no servidor",
                500,
                req.getRequestURI()
        );

        ex.printStackTrace(); // log do erro real

        return ResponseEntity.status(500).body(erro);
    }
}
