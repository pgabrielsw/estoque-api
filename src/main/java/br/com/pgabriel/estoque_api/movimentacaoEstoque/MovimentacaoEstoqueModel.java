package br.com.pgabriel.estoque_api.movimentacaoEstoque;

import br.com.pgabriel.estoque_api.produto.ProdutoModel;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "tb_movimentacao_estoque")
public class MovimentacaoEstoqueModel {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoDeMovimentacao tipoDeMovimentacao;

    @Column(nullable = false)
    private Integer quantidade;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime entradaDoProduto;

    @Column(nullable = true)
    private LocalDateTime dataDeVencimentoDoProduto;

    @ManyToOne
    @JoinColumn(name = "produto_id", nullable = false)
    private ProdutoModel produto;
}
