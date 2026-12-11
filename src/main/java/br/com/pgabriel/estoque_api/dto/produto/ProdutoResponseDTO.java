package br.com.pgabriel.estoque_api.dto.produto;

import br.com.pgabriel.estoque_api.produto.ProdutoModel;

import java.math.BigDecimal;

public record ProdutoResponseDTO(
        Long id,
        String nome,
        String descricao,
        BigDecimal preco,
        String categoria
) {
    public static ProdutoResponseDTO from(ProdutoModel produto) {
        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getCategoria().name()
                );
    }

}