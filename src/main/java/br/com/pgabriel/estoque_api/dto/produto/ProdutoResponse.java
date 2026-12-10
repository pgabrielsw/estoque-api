package br.com.pgabriel.estoque_api.dto.produto;

import br.com.pgabriel.estoque_api.produto.ProdutoModel;

import java.math.BigDecimal;

public record ProdutoResponse(
        Long id,
        String nome,
        String descricao,
        BigDecimal preco,
        Integer quantidade
) {
    public static ProdutoResponse from(ProdutoModel produto) {
        return new ProdutoResponse(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getQuantidade()
                );
    }

}