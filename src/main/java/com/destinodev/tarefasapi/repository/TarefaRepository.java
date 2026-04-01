package com.destinodev.tarefasapi.repository;

import com.destinodev.tarefasapi.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    // Buscar por status (concluída ou pendente)
    List<Tarefa> findByConcluida(boolean concluida);

    // Buscar por prioridade (case insensitive)
    List<Tarefa> findByPrioridadeIgnoreCase(String prioridade);

    // Verificar se existe tarefa com mesmo título
    boolean existsByTitulo(String titulo);

    // Contar por status
    long countByConcluida(boolean concluida);
}
