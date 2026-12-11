package br.com.pgabriel.estoque_api.produto;

import br.com.pgabriel.estoque_api.dto.produto.ProdutoRequest;
import br.com.pgabriel.estoque_api.dto.produto.ProdutoResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public ProdutoResponse cadastrarProduto(ProdutoRequest request) {
        if(produtoRepository.existsByNomeAndDescricao(request.nome(), request.descricao())){
            throw new RuntimeException("Produto já existe");
        }
        var produto = request.toProdutoModel();
        var produtoSalvo = produtoRepository.save(produto);
        return ProdutoResponse.from(produtoSalvo);
    }

    public ProdutoResponse obterProdutoPorId(Long id){
        ProdutoModel produto = produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        return ProdutoResponse.from(produto);
    }

    public List<ProdutoResponse> obterProdutos(){
        return produtoRepository.findAll().stream()
                .map(ProdutoResponse::from)
                .toList();
    }


    public ProdutoResponse atualizarProduto(Long id,ProdutoRequest request) {
        var produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        produto.setNome(request.nome());
        produto.setDescricao(request.descricao());
        produto.setPreco(request.preco());
        produto.setQuantidade(request.quantidade());

        ProdutoModel produtoAtualizado = produtoRepository.save(produto);
        return ProdutoResponse.from(produtoAtualizado);
    }

    public void deletarProduto(Long id) {
        ProdutoModel produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        produtoRepository.delete(produto);
    }
}
