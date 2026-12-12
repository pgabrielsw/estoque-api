# 📦 Estoque API

API REST desenvolvida com **Java e Spring Boot** para gerenciamento de produtos, controle de estoque e registro de movimentações. O projeto também implementa autenticação e autorização utilizando JWT, com o objetivo de aplicar conceitos de desenvolvimento backend, organização em camadas e boas práticas de construção de APIs.

## 🚀 Tecnologias utilizadas

- **Java 25**
- **Spring Boot 4.2.0**
- **Spring Web MVC** – construção dos endpoints REST.
- **Spring Data JPA** – persistência e gerenciamento de entidades.
- **Spring Security** – autenticação e autorização.
- **JWT (JSON Web Token)** – autenticação baseada em tokens.
- **Auth0 Java JWT** – geração e validação de tokens.
- **Spring Validation** – validação de dados de entrada.
- **Hibernate** – mapeamento objeto-relacional.
- **H2 Database** – banco de dados em memória.
- **Lombok** – redução de código repetitivo.
- **Springdoc OpenAPI / Swagger UI** – documentação da API.
- **Maven** – gerenciamento de dependências e build.
- **Docker** – containerização da aplicação.
- **Render** – hospedagem da aplicação.

## ⚙️ Funcionalidades

### 📋 Gerenciamento de produtos
- Cadastro de produtos.
- Consulta de produtos.
- Atualização de informações.
- Remoção de produtos.
- Validação de dados durante as operações.

### 📦 Controle de estoque
- Controle de saldo por produto.
- Consulta da quantidade disponível.
- Atualização automática do saldo conforme as movimentações.
- Criação do registro de estoque na primeira movimentação.
- Prevenção de saldo negativo.

### 🔄 Movimentações de estoque
- Registro de entradas e saídas.
- Histórico de movimentações.
- Associação das movimentações aos respectivos produtos.
- Atualização do saldo de estoque a partir das movimentações.
- Controle transacional para manter a consistência entre saldo e histórico.

### 🔐 Autenticação e segurança
- Cadastro de usuários.
- Autenticação utilizando username e senha.
- Criptografia de senhas com BCrypt.
- Geração de tokens JWT.
- Validação de tokens nas requisições protegidas.
- Controle de acesso utilizando Spring Security.
- Bloqueio de autenticação para usuários inativos.

## 🏗️ Arquitetura e organização

O projeto utiliza uma arquitetura em camadas, separando responsabilidades para facilitar a manutenção e evolução da aplicação.

| Camada | Responsabilidade |
|---|---|
| Controller | Recebimento e tratamento das requisições HTTP. |
| Service | Implementação das regras de negócio. |
| Repository | Comunicação com o banco de dados. |
| Model | Representação das entidades persistidas. |
| DTO | Transporte e validação dos dados. |
| Security | Autenticação, autorização e gerenciamento JWT. |
| Exception | Tratamento centralizado de exceções. |
| Config | Configurações gerais da aplicação e documentação. |

### Modelagem do estoque

A aplicação separa o cadastro do produto, o saldo disponível e o histórico de movimentações.

- **Produto:** representa o item cadastrado.
- **Estoque:** mantém a quantidade atual disponível de cada produto.
- **Movimentação:** registra as entradas e saídas realizadas.

Essa separação permite manter um histórico de operações sem depender exclusivamente da quantidade atual do estoque.

## 🔑 Autenticação JWT

A API utiliza autenticação stateless com Spring Security e JWT.

O fluxo de autenticação funciona da seguinte maneira:

1. O usuário realiza o cadastro.
2. Envia suas credenciais para o endpoint de login.
3. A aplicação valida as credenciais.
4. Um token JWT é gerado.
5. O cliente utiliza o token nas requisições protegidas.

Exemplo de cabeçalho para requisições autenticadas:

```http
Authorization: Bearer SEU_TOKEN_JWT
```

### Endpoints públicos de autenticação

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/usuarios` | Cadastro de usuário. |
| POST | `/auth/login` | Autenticação e geração do token JWT. |

Os demais recursos da API exigem autenticação, conforme as regras configuradas no Spring Security.

## 📖 Documentação da API

A documentação interativa é disponibilizada através do Swagger UI, utilizando Springdoc OpenAPI.

Com ela, é possível visualizar os endpoints, consultar parâmetros, verificar os modelos de dados e realizar requisições diretamente pela interface.

A autenticação JWT também pode ser utilizada pelo Swagger através do mecanismo Bearer Token.

**Acesso local:**

```text
http://localhost:8080/swagger-ui.html
```

**Especificação OpenAPI:**

```text
http://localhost:8080/v3/api-docs
```

## 🛠️ Executando o projeto localmente

### Pré-requisitos

- Java 25 ou superior.
- Git.
- IDE de sua preferência (IntelliJ IDEA, Eclipse ou VS Code).

### 1. Clonar o repositório

```bash
git clone https://github.com/SEU-USUARIO/estoque-api.git
```

### 2. Acessar o diretório

```bash
cd estoque-api
```

### 3. Executar a aplicação

No Windows, utilizando o Maven Wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A aplicação será iniciada na porta 8080, salvo configuração diferente.

## 🗄️ Banco de dados

O projeto utiliza o **H2 Database em memória** para simplificar a execução e os testes da aplicação.

Configuração utilizada:

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:estoquedb;DB_CLOSE_DELAY=-1
    driverClassName: org.h2.Driver
    username: admin
    password: admin
```

**Importante:** por utilizar banco em memória, os dados são perdidos quando o processo da aplicação é encerrado ou reiniciado. Essa configuração foi escolhida para facilitar a demonstração e hospedagem do projeto.

## 🐳 Docker

A aplicação possui um Dockerfile com build em múltiplas etapas:

1. Compilação do projeto utilizando Maven e Java 25.
2. Execução da aplicação em uma imagem com Java Runtime.

Para construir a imagem:

```bash
docker build -t estoque-api .
```

Para executar o container:

```bash
docker run -p 8080:8080 estoque-api
```

## ☁️ Hospedagem

O projeto foi preparado para hospedagem na plataforma Render, utilizando Docker.

A configuração contempla:

- Build automatizado a partir do repositório GitHub.
- Execução através de container Docker.
- Porta dinâmica disponibilizada pela variável de ambiente `PORT`.
- Chave JWT configurável através da variável `JWT_SECRET`.
- Banco H2 em memória.

Como a hospedagem utiliza uma instância gratuita, a aplicação pode sofrer suspensão por inatividade e reinicializações. Nessas situações, os dados armazenados no H2 em memória são perdidos.

## 🎯 Objetivos do projeto

Este projeto foi desenvolvido com o propósito de consolidar conhecimentos em desenvolvimento backend com Java e Spring Boot, explorando conceitos como:

- Desenvolvimento de APIs REST.
- Arquitetura em camadas.
- Programação orientada a objetos.
- Persistência de dados com JPA e Hibernate.
- Implementação de regras de negócio.
- Controle transacional.
- Autenticação e autorização com Spring Security.
- Autenticação baseada em JWT.
- Tratamento global de exceções.
- Documentação de APIs com Swagger.
- Containerização com Docker.
- Publicação de aplicações em ambientes cloud.

---
## 🌐 API publicada

Acesse a aplicação:
https://estoque-api-7a85.onrender.com/

[Documentação Swagger](https://estoque-api-7a85.onrender.com/swagger-ui.html)

**Desenvolvido como projeto de estudo e portfólio em Backend Development.**
