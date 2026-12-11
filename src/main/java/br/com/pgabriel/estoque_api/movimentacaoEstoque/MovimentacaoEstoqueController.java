package br.com.pgabriel.estoque_api.movimentacaoEstoque;

import br.com.pgabriel.estoque_api.dto.movimentacao_estoque.MovimentacaoEstoqueRequestDTO;
import br.com.pgabriel.estoque_api.dto.movimentacao_estoque.MovimentacaoEstoqueResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movimentacao-estoque")
public class MovimentacaoEstoqueController {

    private final MovimentacaoEstoqueService movimentacaoEstoqueService;

    public MovimentacaoEstoqueController(
            MovimentacaoEstoqueService movimentacaoEstoqueService) {
        this.movimentacaoEstoqueService = movimentacaoEstoqueService;
    }

    @PostMapping
    public ResponseEntity<MovimentacaoEstoqueResponseDTO> movimentarProdutoNoEstoque(
            @RequestBody @Valid MovimentacaoEstoqueRequestDTO dadosDoProduto) {

        var response = movimentacaoEstoqueService.movimentarProdutoNoEstoque(dadosDoProduto);

        return ResponseEntity.ok(response);
    }
}




