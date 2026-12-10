package br.com.pgabriel.estoque_api.produto;

import br.com.pgabriel.estoque_api.movimentacaoEstoque.MovimentacaoEstoqueModel;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "tb_produtos")
public class ProdutoModel {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = true)
    private String descricao;

    @Column(nullable = false)
    private double preco;

    @Column(nullable = false)
    private int quantidade;

    @Column(nullable = false)
    private CategoriaDoProduto categoriaDoProduto;

    @OneToMany(mappedBy = "produto")
    private List<MovimentacaoEstoqueModel> movimentacoes = new ArrayList<>(); // Inicia a lista vazia

}
