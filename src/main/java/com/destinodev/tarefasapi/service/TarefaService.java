package com.destinodev.tarefasapi.service;

import com.destinodev.tarefasapi.dto.*;
import com.destinodev.tarefasapi.exception.RegraDeNegocioException;
import com.destinodev.tarefasapi.exception.TarefaNaoEncontradaException;
import com.destinodev.tarefasapi.model.Tarefa;
import com.destinodev.tarefasapi.repository.TarefaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class TarefaService {

    private final TarefaRepository repository;
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    // ==================== Consultas ====================

    public List<TarefaResponse> listarTodas() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<TarefaResponse> listarPorStatus(boolean concluida) {
        return repository.findByConcluida(concluida)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<TarefaResponse> listarPorPrioridade(String prioridade) {
        return repository.findByPrioridadeIgnoreCase(prioridade)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public TarefaResponse buscarPorId(Long id) {
        return toResponse(encontrarOuLancar(id));
    }

    // ==================== Operações ====================

    @Transactional
    public TarefaResponse criar(CriarTarefaRequest req) {
        // Regra: título único
        if (repository.existsByTitulo(req.titulo().trim())) {
            throw new RegraDeNegocioException(
                    "Já existe uma tarefa com o título: " + req.titulo());
        }

        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(req.titulo().trim());
        tarefa.setDescricao(req.descricao());
        tarefa.setPrioridade(req.prioridade().toUpperCase());
        tarefa.setConcluida(false);
        tarefa.setCriadaEm(LocalDateTime.now());

        return toResponse(repository.save(tarefa));
    }

    @Transactional
    public TarefaResponse atualizar(Long id, AtualizarTarefaRequest req) {
        Tarefa tarefa = encontrarOuLancar(id);

        // Regra: não pode atualizar tarefa concluída
        if (tarefa.isConcluida()) {
            throw new RegraDeNegocioException(
                    "Não é possível atualizar uma tarefa concluída");
        }

        if (req.titulo() != null && !req.titulo().isBlank()) {
            // Verifica duplicata apenas se o título mudou
            if (!req.titulo().trim().equals(tarefa.getTitulo())
                    && repository.existsByTitulo(req.titulo().trim())) {
                throw new RegraDeNegocioException(
                        "Já existe uma tarefa com o título: " + req.titulo());
            }
            tarefa.setTitulo(req.titulo().trim());
        }
        if (req.descricao() != null) {
            tarefa.setDescricao(req.descricao());
        }
        if (req.prioridade() != null) {
            tarefa.setPrioridade(req.prioridade().toUpperCase());
        }

        return toResponse(repository.save(tarefa));
    }

    @Transactional
    public TarefaResponse concluir(Long id) {
        Tarefa tarefa = encontrarOuLancar(id);

        if (tarefa.isConcluida()) {
            throw new RegraDeNegocioException("Tarefa já está concluída");
        }

        tarefa.setConcluida(true);
        return toResponse(repository.save(tarefa));
    }

    @Transactional
    public void deletar(Long id) {
        encontrarOuLancar(id); // Verifica existência
        repository.deleteById(id);
    }

    public EstatisticasResponse obterEstatisticas() {
        long total = repository.count();
        long concluidas = repository.countByConcluida(true);
        long pendentes = total - concluidas;
        return new EstatisticasResponse(total, concluidas, pendentes);
    }

    // ==================== Helpers ====================

    private Tarefa encontrarOuLancar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new TarefaNaoEncontradaException(id));
    }

    private TarefaResponse toResponse(Tarefa tarefa) {
        return new TarefaResponse(
                tarefa.getId(),
                tarefa.getTitulo(),
                tarefa.getDescricao(),
                tarefa.getPrioridade(),
                tarefa.isConcluida(),
                tarefa.getCriadaEm() != null
                        ? tarefa.getCriadaEm().format(FORMATTER)
                        : null
        );
    }
}
