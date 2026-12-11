package br.com.pgabriel.estoque_api.produto;

import br.com.pgabriel.estoque_api.dto.produto.ProdutoRequestDTO;
import br.com.pgabriel.estoque_api.dto.produto.ProdutoResponseDTO;
import br.com.pgabriel.estoque_api.exception.CodigoErro;
import br.com.pgabriel.estoque_api.exception.RegraNegocioException;
import br.com.pgabriel.estoque_api.movimentacaoEstoque.MovimentacaoEstoqueModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public ProdutoResponseDTO cadastrarProduto(ProdutoRequestDTO request) {
        if (produtoRepository.existsByNomeIgnoreCase(request.nome())) {
            throw new RegraNegocioException(CodigoErro.MOV02);
        }

        MovimentacaoEstoqueModel movimentacao = new MovimentacaoEstoqueModel();
        movimentacao.setProduto(request.toProdutoModel());
        movimentacao.setQuantidade(0);
        movimentacao.setDataDeVencimentoDoProduto(null);
        movimentacao.setProduto(request.toProdutoModel());
        var produto = request.toProdutoModel();
        var produtoSalvo = produtoRepository.save(produto);
        return ProdutoResponseDTO.from(produtoSalvo);
    }

    public ProdutoResponseDTO obterProdutoPorId(Long id){
        ProdutoModel produto = produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        return ProdutoResponseDTO.from(produto);
    }

    public List<ProdutoResponseDTO> obterProdutos(){
        return produtoRepository.findAll().stream()
                .map(ProdutoResponseDTO::from)
                .toList();
    }


    public ProdutoResponseDTO atualizarProduto(Long id, ProdutoRequestDTO request) {
        var produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        produto.setNome(request.nome());
        produto.setDescricao(request.descricao());
        produto.setPreco(request.preco());
        ProdutoModel produtoAtualizado = produtoRepository.save(produto);
        return ProdutoResponseDTO.from(produtoAtualizado);
    }

    public void deletarProduto(Long id) {
        ProdutoModel produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        produtoRepository.delete(produto);
    }
}
