package br.com.lucas.financeiro.controlefinanceiro.controller;

import br.com.lucas.financeiro.controlefinanceiro.model.Lancamento;
import br.com.lucas.financeiro.controlefinanceiro.service.LancamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/lancamentos")
public class LancamentoController {

    @Autowired
    private LancamentoService service;

    @PostMapping
    public ResponseEntity<Lancamento> create(@RequestBody Lancamento lancamento){
        Lancamento novoLancamento = service.save(lancamento);
        return new ResponseEntity<>(novoLancamento, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Lancamento> list(){
        return service.listALL();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lancamento> findById(@PathVariable Long id) throws Error{
        return service.findById(id).map(lancamento -> ResponseEntity.ok(lancamento))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Lancamento> update(@PathVariable Long id, @RequestBody Lancamento lancamento) throws RuntimeException{
        try {
            Lancamento lancamentoAtualizado = service.update(id, lancamento);
            return ResponseEntity.ok(lancamentoAtualizado);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws RuntimeException{
        try{
            service.delete(id);
            return ResponseEntity.noContent().build();

        } catch (RuntimeException e){
            return ResponseEntity.notFound().build();
        }

    }
}
