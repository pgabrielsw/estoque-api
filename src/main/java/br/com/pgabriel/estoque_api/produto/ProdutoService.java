package br.com.pgabriel.estoque_api.produto;

import br.com.pgabriel.estoque_api.dto.produto.ProdutoRequest;
import br.com.pgabriel.estoque_api.dto.produto.ProdutoResponse;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public ProdutoResponse cadastrarProduto(ProdutoRequest request) {
        var produto = request.toProdutoModel();
        var produtoSalvo = produtoRepository.save(produto);
        return ProdutoResponse.from(produtoSalvo);
    }
}
