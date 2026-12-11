package br.com.pgabriel.estoque_api.exception;

public enum CodigoErro {

    MOV01("Tipo de movimentação inválido"),
    MOV02("Movimentação não encontrada"),

    SYS01("Erro interno do sistema"),
    SYS02("Operação não permitida");

    private final String mensagem;

    CodigoErro(String mensagem) {
        this.mensagem = mensagem;
    }

    public String getCodigo() {
        return name();
    }

    public String getMensagem() {
        return mensagem;
    }
}