package br.com.pgabriel.estoque_api.estoque;

import br.com.pgabriel.estoque_api.produto.ProdutoModel;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "tb_estoque")
public class EstoqueModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "produto_id", nullable = false, unique = true)
    private ProdutoModel produto;

    @Column(nullable = false)
    private Integer quantidadeAtual = 0;
}

