package br.com.lucas.financeiro.controlefinanceiro.repository;

import br.com.lucas.financeiro.controlefinanceiro.model.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {

}
