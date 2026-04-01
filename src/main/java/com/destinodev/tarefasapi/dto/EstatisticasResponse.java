package com.destinodev.tarefasapi.dto;

public record EstatisticasResponse(
        long total,
        long concluidas,
        long pendentes
) {}
