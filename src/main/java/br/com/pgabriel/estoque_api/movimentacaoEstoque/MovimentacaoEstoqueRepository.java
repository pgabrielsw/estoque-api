package br.com.pgabriel.estoque_api.movimentacaoEstoque;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimentacaoEstoqueRepository extends JpaRepository<MovimentacaoEstoqueModel, Long> {
}
