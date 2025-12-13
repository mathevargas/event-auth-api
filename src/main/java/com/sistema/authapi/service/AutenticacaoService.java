package com.sistema.authapi.service;

import com.sistema.authapi.dto.CadastroRequisicao;
import com.sistema.authapi.dto.CadastroResposta;
import com.sistema.authapi.dto.LoginRequisicao;
import com.sistema.authapi.dto.LoginResposta;

public interface AutenticacaoService {

    CadastroResposta cadastrar(CadastroRequisicao requisicao);

    LoginResposta login(LoginRequisicao requisicao);

    LoginResposta ativar(com.sistema.authapi.dto.AtivarRequisicao requisicao);
}
