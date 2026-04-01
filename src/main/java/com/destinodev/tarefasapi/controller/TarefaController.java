package com.destinodev.tarefasapi.controller;

import com.destinodev.tarefasapi.dto.*;
import com.destinodev.tarefasapi.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService service;

    public TarefaController(TarefaService service) {
        this.service = service;
    }

    /**
     * GET /tarefas — Lista todas as tarefas com filtros opcionais
     * Exemplos:
     *   GET /tarefas
     *   GET /tarefas?concluida=false
     *   GET /tarefas?prioridade=ALTA
     */
    @GetMapping
    public ResponseEntity<List<TarefaResponse>> listar(
            @RequestParam(required = false) Boolean concluida,
            @RequestParam(required = false) String prioridade) {

        if (concluida != null) {
            return ResponseEntity.ok(service.listarPorStatus(concluida));
        }
        if (prioridade != null) {
            return ResponseEntity.ok(service.listarPorPrioridade(prioridade));
        }
        return ResponseEntity.ok(service.listarTodas());
    }

    /**
     * GET /tarefas/{id} — Busca uma tarefa por ID
     * Retorna 404 se não encontrada
     */
    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    /**
     * POST /tarefas — Cria uma nova tarefa
     * Retorna 201 Created com Location header
     */
    @PostMapping
    public ResponseEntity<TarefaResponse> criar(
            @RequestBody @Valid CriarTarefaRequest req) {
        TarefaResponse criada = service.criar(req);
        URI location = URI.create("/tarefas/" + criada.id());
        return ResponseEntity.created(location).body(criada);
    }

    /**
     * PUT /tarefas/{id} — Atualiza uma tarefa existente
     * Campos não informados (null) não são alterados
     */
    @PutMapping("/{id}")
    public ResponseEntity<TarefaResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AtualizarTarefaRequest req) {
        return ResponseEntity.ok(service.atualizar(id, req));
    }

    /**
     * PATCH /tarefas/{id}/concluir — Marca uma tarefa como concluída
     * Retorna 400 se já estiver concluída
     */
    @PatchMapping("/{id}/concluir")
    public ResponseEntity<TarefaResponse> concluir(@PathVariable Long id) {
        return ResponseEntity.ok(service.concluir(id));
    }

    /**
     * DELETE /tarefas/{id} — Remove uma tarefa
     * Retorna 204 No Content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * GET /tarefas/estatisticas — Retorna resumo estatístico
     */
    @GetMapping("/estatisticas")
    public ResponseEntity<EstatisticasResponse> estatisticas() {
        return ResponseEntity.ok(service.obterEstatisticas());
    }
}
