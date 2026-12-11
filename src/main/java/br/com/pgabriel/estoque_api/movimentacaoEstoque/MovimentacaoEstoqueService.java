package br.com.pgabriel.estoque_api.movimentacaoEstoque;

import br.com.pgabriel.estoque_api.dto.movimentacao_estoque.MovimentacaoEstoqueRequestDTO;
import br.com.pgabriel.estoque_api.dto.movimentacao_estoque.MovimentacaoEstoqueResponseDTO;
import br.com.pgabriel.estoque_api.estoque.EstoqueModel;
import br.com.pgabriel.estoque_api.estoque.EstoqueRepository;
import br.com.pgabriel.estoque_api.produto.ProdutoModel;
import br.com.pgabriel.estoque_api.produto.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class MovimentacaoEstoqueService {

    private final MovimentacaoEstoqueRepository movimentacaoEstoqueRepository;
    private final ProdutoRepository produtoRepository;
    private final EstoqueRepository estoqueRepository;

    public MovimentacaoEstoqueService(
            MovimentacaoEstoqueRepository movimentacaoEstoqueRepository,
            ProdutoRepository produtoRepository,
            EstoqueRepository estoqueRepository) {

        this.movimentacaoEstoqueRepository = movimentacaoEstoqueRepository;
        this.produtoRepository = produtoRepository;
        this.estoqueRepository = estoqueRepository;
    }

    @Transactional
    public MovimentacaoEstoqueResponseDTO movimentarProdutoNoEstoque(
            MovimentacaoEstoqueRequestDTO dadosDoProduto) {

        // 1. Busca o produto
        var produto = produtoRepository.findById(dadosDoProduto.produtoId())
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        // 2. Valida a quantidade informada
        if (dadosDoProduto.quantidade() == null || dadosDoProduto.quantidade() <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        // 3. Busca o estoque ou cria um automaticamente
        var estoque = estoqueRepository.findByProdutoId(produto.getId())
                .orElseGet(() -> criarEstoqueInicial(produto));

        // 4. Atualiza o saldo conforme o tipo de movimentação
        if (dadosDoProduto.tipoDeMovimentacao() == TipoDeMovimentacao.ENTRADA) {

            estoque.setQuantidadeAtual(
                    estoque.getQuantidadeAtual() + dadosDoProduto.quantidade()
            );

        } else if (dadosDoProduto.tipoDeMovimentacao() == TipoDeMovimentacao.SAIDA) {

            if (estoque.getQuantidadeAtual() < dadosDoProduto.quantidade()) {
                throw new IllegalArgumentException("Saldo insuficiente em estoque.");
            }

            estoque.setQuantidadeAtual(
                    estoque.getQuantidadeAtual() - dadosDoProduto.quantidade()
            );

        } else {
            throw new IllegalArgumentException("Tipo de movimentação inválido.");
        }

        // 5. Salva o saldo atualizado
        estoqueRepository.save(estoque);

        // 6. Cria o registro da movimentação
        MovimentacaoEstoqueModel movimentacao = new MovimentacaoEstoqueModel();

        movimentacao.setProduto(produto);
        movimentacao.setTipoDeMovimentacao(dadosDoProduto.tipoDeMovimentacao());
        movimentacao.setQuantidade(dadosDoProduto.quantidade());
        movimentacao.setDataDeVencimentoDoProduto(
                dadosDoProduto.dataDeVencimentoDoProduto()
        );

        var movimentacaoSalva = movimentacaoEstoqueRepository.save(movimentacao);

        // 7. Retorna a movimentação registrada
        return MovimentacaoEstoqueResponseDTO.from(movimentacaoSalva);
    }

    private EstoqueModel criarEstoqueInicial(ProdutoModel produto) {

        EstoqueModel estoque = new EstoqueModel();

        estoque.setProduto(produto);
        estoque.setQuantidadeAtual(0);

        return estoque;
    }
}
