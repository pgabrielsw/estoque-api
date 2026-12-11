package br.com.pgabriel.estoque_api.exception;

public enum CodigoSucesso {
    EST001("Estoque consultado com sucesso"),

    MOV001("Movimentação registrada com sucesso");

    private final String mensagem;

    CodigoSucesso(String mensagem) {
        this.mensagem = mensagem;
    }

    public String getCodigo() {
        return name();
    }

    public String getMensagem() {
        return mensagem;
    }
}

