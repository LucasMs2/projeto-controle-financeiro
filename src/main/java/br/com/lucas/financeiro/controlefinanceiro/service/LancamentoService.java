package br.com.lucas.financeiro.controlefinanceiro.service;

import br.com.lucas.financeiro.controlefinanceiro.model.Lancamento;
import br.com.lucas.financeiro.controlefinanceiro.repository.LancamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class LancamentoService {

    @Autowired
    private LancamentoRepository repository;

    @Transactional
    public Lancamento save(Lancamento lancamento){
        return repository.save(lancamento);
    }

    public List<Lancamento> listALL(){
        return repository.findAll();
    }

    public Optional<Lancamento> findById(Long id){
        return repository.findById(id);
    }

    public Lancamento update(Long id, Lancamento lancamentoAtualizado) throws RuntimeException{
        Lancamento lancamentoAtual = repository.findById(id).orElseThrow(()
                -> new RuntimeException("Lançamento não encontrado " + id));

        lancamentoAtual.setDescricao(lancamentoAtualizado.getDescricao());
        lancamentoAtual.setValor(lancamentoAtualizado.getValor());
        lancamentoAtual.setData(lancamentoAtualizado.getData());
        lancamentoAtual.setTipo(lancamentoAtualizado.getTipo());

        return repository.save(lancamentoAtual);
    }

    @Transactional
    public void delete(Long id) throws RuntimeException{
        if(!repository.existsById(id)){
            throw new RuntimeException("Lancamento não encontrado com o id: " + id);
        }
        repository.deleteById(id);
    }
}
