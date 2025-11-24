package com.sistema.authapi.logs;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LogRequisicaoInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

        String metodo = request.getMethod();
        String caminho = request.getRequestURI();
        String ip = request.getRemoteAddr();

        System.out.println("📌 LOG API → " + metodo + " " + caminho + " | IP: " + ip);

        return true;
    }
}
