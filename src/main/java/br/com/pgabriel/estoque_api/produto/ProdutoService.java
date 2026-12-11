package br.com.pgabriel.estoque_api.produto;

import br.com.pgabriel.estoque_api.dto.produto.ProdutoRequestDTO;
import br.com.pgabriel.estoque_api.dto.produto.ProdutoResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public ProdutoResponseDTO cadastrarProduto(ProdutoRequestDTO request) {
        if(produtoRepository.existsByNomeAndDescricao(request.nome(), request.descricao())){
            throw new RuntimeException("Produto já existe");
        }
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
        produto.setQuantidade(request.quantidade());

        ProdutoModel produtoAtualizado = produtoRepository.save(produto);
        return ProdutoResponseDTO.from(produtoAtualizado);
    }

    public void deletarProduto(Long id) {
        ProdutoModel produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        produtoRepository.delete(produto);
    }
}
