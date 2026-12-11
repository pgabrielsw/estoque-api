package br.com.pgabriel.estoque_api.dto.produto;


import br.com.pgabriel.estoque_api.produto.CategoriaDoProduto;
import br.com.pgabriel.estoque_api.produto.ProdutoModel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProdutoRequestDTO(

        // quantidade, preco, descricao, nome
        @NotBlank(message = "O nome do produto não pode ser nulo ou vazio")
        @Size(max = 100, message = "deve ter no máximo 100 caracteres")
        String nome,

        String descricao,

        @NotNull(message = "O preço do produto não pode ser nulo ou vazio")
        BigDecimal preco,

        @NotNull(message = "A quantidade do produto não pode ser nula ou vazia")
        Integer quantidade,

        @NotNull
        CategoriaDoProduto categoria


) {
    public ProdutoModel toProdutoModel() {
        ProdutoModel produto = new ProdutoModel();
        produto.setNome(this.nome);
        produto.setDescricao(this.descricao);
        produto.setPreco(this.preco);
        produto.setQuantidade(this.quantidade);
        produto.setCategoria(this.categoria);
        return produto;
    }
}