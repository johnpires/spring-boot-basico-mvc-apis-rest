package com.destinodev.tarefasapi.dto;

import jakarta.validation.constraints.*;

public record AtualizarTarefaRequest(

        @Size(min = 3, max = 200, message = "Título deve ter entre 3 e 200 caracteres")
        String titulo,

        @Size(max = 1000, message = "Descrição deve ter no máximo 1000 caracteres")
        String descricao,

        @Pattern(
                regexp = "ALTA|MEDIA|BAIXA|alta|media|baixa",
                message = "Prioridade deve ser ALTA, MEDIA ou BAIXA"
        )
        String prioridade

) {}
