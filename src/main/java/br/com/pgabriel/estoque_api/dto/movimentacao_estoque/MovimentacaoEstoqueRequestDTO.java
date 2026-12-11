package br.com.pgabriel.estoque_api.dto.movimentacao_estoque;

import br.com.pgabriel.estoque_api.movimentacaoEstoque.TipoDeMovimentacao;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record MovimentacaoEstoqueRequestDTO(

        @NotNull
        Long produtoId,

        @NotNull
        TipoDeMovimentacao tipoDeMovimentacao,

        @NotNull
        @Positive
        Integer quantidade,

        LocalDateTime dataDeVencimentoDoProduto

) {}
