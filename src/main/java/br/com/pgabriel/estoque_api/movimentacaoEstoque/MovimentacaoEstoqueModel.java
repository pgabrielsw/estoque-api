package br.com.pgabriel.estoque_api.movimentacaoEstoque;

import br.com.pgabriel.estoque_api.produto.ProdutoModel;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "tb_estoque")
public class MovimentacaoEstoqueModel {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private TipoDeMovimentacao tipoDeMovimentacao;

    @Column(nullable = false)
    private Long quantidade;

    @Column(nullable = false)
    @CreationTimestamp
    private LocalDateTime entradaDoProduto;

    @Column(nullable = true)
    private LocalDateTime dataDeVencimentoDoProduto;

    @ManyToOne
    @JoinColumn(name = "produto_id")
    private ProdutoModel produto;
}
