AUTH API — Serviço de Autenticação (Spring Boot + PostgreSQL + JWT)

Este microserviço é responsável por cadastro de usuários, login, autenticação via token JWT, e consulta de perfis.
Faz parte da arquitetura de microserviços do Sistema de Eventos.

1. Objetivo

Gerenciar a autenticação centralizada do sistema:

Registro de novos usuários

Login com validação de senha

Geração de token JWT

Proteção de rotas com Spring Security

Consulta e complementação de dados de usuários

Integração com demais APIs (Gate / Certificados / Eventos)

2. Tecnologias Utilizadas
   Tecnologia	Finalidade
   Java 21	Linguagem
   Spring Boot	Backend REST
   Spring Security	Autenticação e autorização
   JPA / Hibernate	ORM
   PostgreSQL	Banco de dados
   JWT (jjwt)	Token e validação
   Lombok	Reduz código boilerplate
   Swagger	Documentação de API
3. Estrutura do Projeto
   src/main/java/com/sistema/authapi
   ├─ config
   │   ├─ ConfiguracaoSenha
   │   └─ WebMvcConfig
   │
   ├─ controller
   │   ├─ AutenticacaoController
   │   └─ UsuarioController
   │
   ├─ dto
   │   ├─ CadastroRequisicao
   │   ├─ CadastroResposta
   │   ├─ LoginRequisicao
   │   ├─ LoginResposta
   │   ├─ UsuarioCriacaoRequest
   │   ├─ UsuarioCompletarRequest
   │   └─ UsuarioResponse
   │
   ├─ entity
   │   └─ Usuario
   │
   ├─ exception
   │   ├─ ApiException
   │   ├─ ErroResposta
   │   └─ GlobalExceptionHandler
   │
   ├─ logs
   │   └─ LogRequisicaoInterceptor
   │
   ├─ repository
   │   └─ UsuarioRepository
   │
   ├─ security
   │   ├─ JwtFiltro
   │   ├─ JwtServico
   │   └─ SegurancaConfig
   │
   ├─ service
   │   ├─ AutenticacaoService
   │   ├─ UsuarioService
   │   └─ impl
   │       ├─ AutenticacaoServiceImpl
   │       └─ UsuarioServiceImpl
   │
   └─ AuthApiJavaApplication

4. Autenticação

A autenticação é feita via JWT.
Após o login o cliente recebe um token:

Authorization: Bearer <TOKEN>


Todas as rotas fora de /auth/** exigem token válido.

5. Endpoints
   5.1 Cadastro de Usuário

POST /auth/cadastrar

Request:

{
"nome": "Usuário Teste",
"email": "teste@email.com",
"senha": "123"
}


Response:

{
"mensagem": "Usuário criado com sucesso!"
}

5.2 Login

POST /auth/login

Request:

{
"email": "teste@email.com",
"senha": "123"
}


Response:

{
"token": "eyJhbGciOiJIUzI1NiJ9..."
}


Utilize esse token nos endpoints protegidos.

5.3 Buscar Usuário por ID

GET /usuarios/{id}

Headers:

Authorization: Bearer <TOKEN>


Response:

{
"id": 1,
"nome": "Usuário Teste",
"email": "teste@email.com"
}

5.4 Criar Usuário Manualmente (uso interno)

POST /usuarios

Utilizado pela Gate API ou para criação administrativa.

Body:

{
"nome": "Visitante",
"email": "visita@email.com",
"senha": "abc123"
}

5.5 Completar Cadastro

PATCH /usuarios/{id}/completar

Utilizado quando o usuário foi criado parcialmente.

Body:

{
"nome": "Nome atualizado"
}

6. Segurança (Spring Security)

Rotas públicas: /auth/**

JWT validado via JwtFiltro

Sistema stateless

Sessões desativadas

Cookies não utilizados

7. Senhas (BCrypt)

As senhas não são armazenadas em texto.
No cadastro:

passwordEncoder.encode(senha)


Salva no banco como hash irreversível, ex.:

$2a$10$Gh9D....


No login:

passwordEncoder.matches(senhaDigitada, senhaHash)


Nenhum cenário retorna a senha original.

8. Banco de Dados (PostgreSQL)

Tabela criada automaticamente pelo JPA:

usuarios
├─ id (PK)
├─ nome
├─ email (unique)
└─ senha (hash bCrypt)

9. Configuração — application.properties
   spring.application.name=auth-api-java

spring.datasource.url=jdbc:postgresql://localhost:5432/authdb
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8081

10. Documentação Swagger

Endpoints disponíveis em:

http://localhost:8081/swagger-ui/index.html


JSON OpenAPI:

http://localhost:8081/v3/api-docs

11. Como executar localmente

Criar banco:

CREATE DATABASE authdb;


Ajustar usuário/senha no application.properties

Rodar:

Abrir o projeto no IntelliJ

Executar a classe AuthApiJavaApplication

12. Testes via Postman
    Fluxo completo recomendado:

Cadastro

POST /auth/cadastrar


Login

POST /auth/login


Copiar o token recebido.

Consultar usuário:

GET /usuarios/{id}
Authorization: Bearer <TOKEN>

13. Status do Microserviço

Cadastro: OK

Login: OK

JWT: OK

Busca: OK

Completar cadastro: OK

Proteção de rotas: OK

Swagger: OK

14. Futuras Melhorias

Refresh Token

Perfis de acesso (ADMIN / ORGANIZADOR / PORTEIRO / USUARIO)

Redefinição de senha

2FA / OTP

Expiração dinâmica por perfil

Logout server-side

Rate limiting

15. Desenvolvido por

Matheus Vargas — Backend Java Spring Boot / Auth Service