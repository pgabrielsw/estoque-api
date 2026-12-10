package br.com.pgabriel.estoque_api.produto;

import br.com.pgabriel.estoque_api.dto.produto.ProdutoRequest;
import br.com.pgabriel.estoque_api.dto.produto.ProdutoResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    public ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<ProdutoResponse> cadastrarProduto(
            @Valid @RequestBody ProdutoRequest produtoRequest) {
        var produtoNovo = produtoService.cadastrarProduto(produtoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoNovo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse> obterProdutoPorId(@PathVariable Long id) {
        var produto = produtoService.obterProdutoPorId(id);
        return ResponseEntity.ok(produto);
    }

    @GetMapping()
    public ResponseEntity<List<ProdutoResponse>> obterProdutos() {
        var produtos = produtoService.obterProdutos();
        return ResponseEntity.ok(produtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponse> atualizarProduto(@PathVariable Long id, @Valid @RequestBody ProdutoRequest produtoRequest) {
        var produtoAtualizado = produtoService.atualizarProduto(id, produtoRequest);
        return ResponseEntity.ok(produtoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        produtoService.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }
}
