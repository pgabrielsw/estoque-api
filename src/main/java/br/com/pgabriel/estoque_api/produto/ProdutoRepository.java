package br.com.pgabriel.estoque_api.produto;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {

    boolean existsByNomeAndDescricao(String nome, String descricao);
}
