package br.com.pgabriel.estoque_api.dto.movimentacao_estoque;

import br.com.pgabriel.estoque_api.movimentacaoEstoque.MovimentacaoEstoqueModel;
import br.com.pgabriel.estoque_api.movimentacaoEstoque.TipoDeMovimentacao;

import java.time.LocalDateTime;

public record MovimentacaoEstoqueResponseDTO(
        Long id,
        TipoDeMovimentacao tipoDeMovimentacao,
        Integer quantidade,
        LocalDateTime entradaDoProduto,
        LocalDateTime dataDeVencimentoDoProduto,
        Long produtoId,
        String nomeProduto
) {

    public static MovimentacaoEstoqueResponseDTO from(
            MovimentacaoEstoqueModel movimentacaoEstoque) {

        return new MovimentacaoEstoqueResponseDTO(
                movimentacaoEstoque.getId(),
                movimentacaoEstoque.getTipoDeMovimentacao(),
                movimentacaoEstoque.getQuantidade(),
                movimentacaoEstoque.getEntradaDoProduto(),
                movimentacaoEstoque.getDataDeVencimentoDoProduto(),
                movimentacaoEstoque.getProduto().getId(),
                movimentacaoEstoque.getProduto().getNome()
        );

    }

}