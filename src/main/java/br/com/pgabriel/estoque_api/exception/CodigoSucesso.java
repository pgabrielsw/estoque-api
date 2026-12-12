package br.com.pgabriel.estoque_api.exception;

public enum CodigoSucesso {


    // Produtos
    PDP001("Produto cadastrado com sucesso"),
    PDP002("Produto consultado com sucesso"),
    PDP003("Produto atualizado com sucesso"),
    PDP004("Produto excluído com sucesso"),

    // Estoque
    EST001("Estoque consultado com sucesso"),

    // Movimentações
    MOV001("Movimentação registrada com sucesso"),

    // Usuários
    USR001("Usuário cadastrado com sucesso"),

    AUTH001("Autenticação realizada com sucesso");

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