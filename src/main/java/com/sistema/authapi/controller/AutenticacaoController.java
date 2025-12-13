package com.sistema.authapi.controller;

import com.sistema.authapi.dto.CadastroRequisicao;
import com.sistema.authapi.dto.CadastroResposta;
import com.sistema.authapi.dto.LoginRequisicao;
import com.sistema.authapi.dto.LoginResposta;
import com.sistema.authapi.dto.AtivarRequisicao;
import com.sistema.authapi.service.AutenticacaoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AutenticacaoController {

    private final AutenticacaoService autenticacaoService;

    public AutenticacaoController(AutenticacaoService autenticacaoService) {
        this.autenticacaoService = autenticacaoService;
    }

    @PostMapping("/cadastrar")
    public CadastroResposta cadastrar(@RequestBody CadastroRequisicao requisicao) {
        return autenticacaoService.cadastrar(requisicao);
    }

    @PostMapping("/login")
    public LoginResposta login(@RequestBody LoginRequisicao requisicao) {
        return autenticacaoService.login(requisicao);
    }


@PostMapping("/ativar")
public LoginResposta ativar(@RequestBody AtivarRequisicao requisicao) {
    return autenticacaoService.ativar(requisicao);
}

}
