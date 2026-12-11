package br.com.pgabriel.estoque_api.produto;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {

    boolean existsByNomeIgnoreCase(String nome);
    boolean existsByNomeAndDescricao(String nome, String descricao);
}
