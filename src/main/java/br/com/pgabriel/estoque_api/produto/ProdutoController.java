package br.com.pgabriel.estoque_api.produto;

import br.com.pgabriel.estoque_api.dto.produto.ProdutoRequestDTO;
import br.com.pgabriel.estoque_api.dto.produto.ProdutoResponseDTO;
import br.com.pgabriel.estoque_api.dto.response.ApiResponse;
import br.com.pgabriel.estoque_api.exception.CodigoErro;
import br.com.pgabriel.estoque_api.exception.CodigoSucesso;
import br.com.pgabriel.estoque_api.exception.RegraNegocioException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    public final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProdutoResponseDTO>> cadastrarProduto(
            @RequestBody @Valid ProdutoRequestDTO dadosDoProduto) {

        var produto = produtoService.cadastrarProduto(dadosDoProduto);

        var response = new ApiResponse<>(
                true,
                CodigoSucesso.EST001.getCodigo(),
                CodigoSucesso.MOV001.getMensagem(),
                produto
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> obterProdutoPorId(@PathVariable Long id) {
        var produto = produtoService.obterProdutoPorId(id);
        return ResponseEntity.ok(produto);
    }

    @GetMapping()
    public ResponseEntity<List<ProdutoResponseDTO>> obterProdutos() {
        var produtos = produtoService.obterProdutos();
        return ResponseEntity.ok(produtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> atualizarProduto(@PathVariable Long id, @Valid @RequestBody ProdutoRequestDTO produtoRequestDTO) {
        var produtoAtualizado = produtoService.atualizarProduto(id, produtoRequestDTO);
        return ResponseEntity.ok(produtoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        produtoService.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }
}
