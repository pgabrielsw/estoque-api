package br.com.pgabriel.estoque_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

public enum CodigoErro {

    MOV01("Tipo de movimentação inválido", HttpStatus.valueOf(422)),
    MOV02("Movimentação não encontrada", HttpStatus.valueOf(404)),

    SYS01("Erro interno do sistema", HttpStatus.valueOf(500)),
    SYS02("Operação não permitida", HttpStatus.valueOf(403));

    private final String mensagem;
    private final HttpStatusCode statusCode;

    CodigoErro(String mensagem, HttpStatus statusCode) {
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