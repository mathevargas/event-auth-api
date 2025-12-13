AUTH API — Serviço de Autenticação e Usuários (JWT) — Java + Spring Boot + PostgreSQL

Este microserviço é responsável por cadastro, login, emissão/validação de JWT, e gestão de usuários (consulta e completar cadastro).
Ele é a fonte oficial de autenticação do Sistema de Eventos e é consumido pelo Portal Web e pelas demais APIs (Events / Certificates).

1) Objetivo

Centralizar autenticação e usuários do sistema:

Cadastro de usuário (com senha)

Login com validação de senha (BCrypt)

Geração de token JWT (Bearer)

Proteção de rotas com Spring Security (stateless)

Consultas de usuários (por id e por e-mail)

Completar cadastro (usuário criado sem senha em algum fluxo anterior)

Fornecer papel/perfil (ex.: ADMIN, PORTEIRO, USER) dentro do JWT ou no retorno do login

2) Tecnologias Utilizadas

Java (JDK 21+ / conforme seu ambiente)

Spring Boot (REST)

Spring Security (autenticação/autorização)

Spring Web

Spring Data JPA / Hibernate (ORM)

PostgreSQL (banco)

JWT (ex.: jjwt) — geração/validação do token

BCrypt (PasswordEncoder) — hash de senha

Lombok — redução de boilerplate

Swagger / springdoc-openapi — documentação

3) Estrutura do Projeto

src/main/java/com/sistema/authapi/

config/

CorsConfig.java (CORS do portal)

ConfiguracaoSenha.java (PasswordEncoder)

controller/

AutenticacaoController.java

UsuarioController.java

dto/

CadastroRequisicao, CadastroResposta

LoginRequisicao, LoginResposta

UsuarioCompletarRequest, UsuarioResponse, etc.

entity/

Usuario.java

exception/

ApiException, ErroResposta, GlobalExceptionHandler

logs/

LogRequisicaoInterceptor (logs de request)

repository/

UsuarioRepository.java

security/

SegurancaConfig.java

JwtFiltro.java

JwtServico.java

service/

interfaces + impl/ (AutenticacaoServiceImpl, UsuarioServiceImpl)

AuthApiJavaApplication.java

4) Autenticação (JWT)

Após login bem-sucedido, a API retorna um JWT.

O cliente usa em chamadas protegidas:

Authorization: Bearer <TOKEN>

O sistema é STATELESS:

Sem sessão em servidor

Sem cookies

Sem armazenamento de sessão (tudo via token)

5) CORS (Portal Web)

Como o portal roda em http://127.0.0.1:5500/5501 (Live Server), a Auth API precisa liberar CORS nessas origens.

Arquivos envolvidos (no seu projeto):

config/CorsConfig.java

security/SegurancaConfig.java (habilita .cors() no SecurityFilterChain)

6) Endpoints (principais)
   6.1 Cadastro (Portal)

POST /auth/cadastrar (público)

Body:

{ "nome": "Usuário Teste", "email": "teste@email.com", "senha": "123" }


Resposta (exemplo):

{ "mensagem": "Usuário criado com sucesso!", "id": 1 }

6.2 Login (Portal)

POST /auth/login (público)

Body:

{ "email": "teste@email.com", "senha": "123" }


Resposta (exemplo):

{
"token": "eyJhbGciOiJIUzI1NiJ9....",
"email": "teste@email.com",
"role": "USER"
}

6.3 Buscar usuário por ID

GET /usuarios/{id} (protegido)

Header:
Authorization: Bearer <TOKEN>

Resposta:

{ "id": 1, "nome": "Usuário Teste", "email": "teste@email.com" }

6.4 Buscar usuário por e-mail (usado pelo portal)

GET /usuarios/por-email?email=... (protegido — conforme sua config atual)

Header:
Authorization: Bearer <TOKEN>

Resposta:

{ "id": 1, "nome": "Usuário Teste", "email": "teste@email.com" }


Esse endpoint é usado no fluxo de completar cadastro do portal para descobrir o id pelo e-mail.

6.5 Completar cadastro

PATCH /usuarios/{id}/completar (protegido)

Body:

{ "nome": "Nome Atualizado", "senha": "NovaSenha123" }


Resposta (exemplo):

{ "mensagem": "Cadastro completado com sucesso!" }

7) Segurança (Spring Security)

Rotas públicas:

/auth/login

/auth/cadastrar

Swagger/OpenAPI (conforme config)

Rotas protegidas:

/usuarios/** (GET/PATCH, etc.)

JWT validado via JwtFiltro

SessionCreationPolicy.STATELESS

8) Senhas (BCrypt)

Senha nunca é armazenada em texto puro.

No cadastro/completar:

passwordEncoder.encode(senha)

No login:

passwordEncoder.matches(senhaDigitada, senhaHash)

9) Banco de Dados (PostgreSQL)

Banco típico: authdb

Tabela principal:
usuarios

id (PK)

nome

email (unique)

senha (hash BCrypt)

(opcional) role/perfil (se você persistir o perfil)

10) Configuração (application.properties)

Exemplo:

spring.datasource.url=jdbc:postgresql://localhost:5432/authdb
spring.datasource.username=postgres
spring.datasource.password=postgres

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

jwt.secret=...
jwt.expiration=3600000

server.port=8081

11) Swagger / OpenAPI

Swagger UI:

http://localhost:8081/swagger-ui/index.html

OpenAPI JSON:

http://localhost:8081/v3/api-docs

12) Como executar localmente

Criar banco:

CREATE DATABASE authdb;


Configurar application.properties

Rodar no IntelliJ:

Executar AuthApiJavaApplication

13) Teste rápido (fluxo recomendado)

POST /auth/cadastrar

POST /auth/login → pegar token

GET /usuarios/por-email?email=... com Bearer

PATCH /usuarios/{id}/completar com Bearer

14) Status do Microserviço (MVP)

Cadastro: ✅ OK

Login: ✅ OK

JWT: ✅ OK

Proteção de rotas: ✅ OK

Buscar por e-mail: ✅ OK

Completar cadastro: ✅ OK

Swagger: ✅ OK

CORS com portal: ✅ OK (dependente da origem/portas configuradas)

15) Desenvolvido por

Matheus Vargas — Auth API (Java Spring Boot + PostgreSQL + JWT + Spring Security)