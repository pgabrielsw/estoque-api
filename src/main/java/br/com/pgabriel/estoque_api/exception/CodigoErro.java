package br.com.pgabriel.estoque_api.exception;

import org.springframework.http.HttpStatusCode;

public enum CodigoErro {

    MOV01("Tipo de movimentação inválido", HttpStatusCode.valueOf(422)),
    MOV02("Movimentação não encontrada", HttpStatusCode.valueOf(404)),

    SYS01("Erro interno do sistema", HttpStatusCode.valueOf(500)),
    SYS02("Operação não permitida", HttpStatusCode.valueOf(403)),

    USR01("Nome de usuário já cadastrado", HttpStatusCode.valueOf(409)),
    USR02("E-mail já cadastrado", HttpStatusCode.valueOf(409));

    private final String mensagem;
    private final HttpStatusCode statusCode;

    CodigoErro(String mensagem, HttpStatusCode statusCode) {
        this.statusCode = statusCode;
        this.mensagem = mensagem;
    }

    public String getCodigo() {
        return name();
    }

    public String getMensagem() {
        return mensagem;
    }

    public HttpStatusCode getStatusCode() {
        return statusCode;
    }
}