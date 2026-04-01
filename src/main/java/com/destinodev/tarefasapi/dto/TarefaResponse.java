package com.destinodev.tarefasapi.dto;

public record TarefaResponse(
        Long id,
        String titulo,
        String descricao,
        String prioridade,
        boolean concluida,
        String criadaEm
) {}
