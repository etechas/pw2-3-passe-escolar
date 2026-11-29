package com.example.pw2_3_passe_escolar.Controller;
import com.example.pw2_3_passe_escolar.Model.SolicitacaoCarteirinha;
import com.example.pw2_3_passe_escolar.Repository.SolicitacaoCarteirinhaRepository;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/carteirinhas-transporte")
public class SolicitacaoCarteirinhaController {

    @Autowired
    private SolicitacaoCarteirinhaRepository repository;

    @GetMapping
    public ResponseEntity<List<SolicitacaoCarteirinha>> listarTodas() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitacaoCarteirinha> buscarPorId(@PathVariable Long id) {
        SolicitacaoCarteirinha solicitacao = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Solicitação não encontrada"));
        return ResponseEntity.ok(solicitacao);
    }

    @PostMapping
    public ResponseEntity<SolicitacaoCarteirinha> cadastrar(@Valid @RequestBody SolicitacaoCarteirinha solicitacao) {
        solicitacao.setDataSolicitacao(LocalDate.now());
        solicitacao.setStatus("SOLICITADO");
        solicitacao.setDataRetiradaPrevista(null);
        SolicitacaoCarteirinha salva = repository.save(solicitacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SolicitacaoCarteirinha> atualizar(@PathVariable Long id, @Valid @RequestBody SolicitacaoCarteirinha dadosAtualizados) {
        SolicitacaoCarteirinha existente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Solicitação não encontrada"));

        existente.setNomeEstudante(dadosAtualizados.getNomeEstudante());
        existente.setMatricula(dadosAtualizados.getMatricula());
        existente.setLinhaOnibus(dadosAtualizados.getLinhaOnibus());

        return ResponseEntity.ok(repository.save(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Solicitação não encontrada");
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/avancar-status")
    public ResponseEntity<SolicitacaoCarteirinha> avancarStatus(@PathVariable Long id) {
        SolicitacaoCarteirinha solicitacao = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Solicitação não encontrada"));

        switch (solicitacao.getStatus()) {
            case "SOLICITADO":
                solicitacao.setStatus("EM_CONFECCAO");
                solicitacao.setDataRetiradaPrevista(LocalDate.now().plusDays(5));
                break;
            case "EM_CONFECCAO":
                solicitacao.setStatus("PRONTO_RETIRADA");
                break;
            case "PRONTO_RETIRADA":
                solicitacao.setStatus("ENTREGUE");
                break;
            default:
                throw new ResponseStatusException(HttpStatus.CONFLICT, "A carteirinha já se encontra no status final (ENTREGUE).");
        }

        return ResponseEntity.ok(repository.save(solicitacao));
    }
}
