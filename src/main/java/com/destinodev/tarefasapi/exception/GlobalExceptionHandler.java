package com.destinodev.tarefasapi.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TarefaNaoEncontradaException.class)
    public ResponseEntity<Map<String, Object>> handleNaoEncontrado(
            TarefaNaoEncontradaException ex) {
        return ResponseEntity.status(404)
                .body(buildErro(404, "Não encontrado", ex.getMessage()));
    }

    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<Map<String, Object>> handleNegocio(
            RegraDeNegocioException ex) {
        return ResponseEntity.badRequest()
                .body(buildErro(400, "Regra de negócio", ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidacao(
            MethodArgumentNotValidException ex) {

        List<String> detalhes = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .sorted()
                .collect(Collectors.toList());

        Map<String, Object> body = buildErro(400, "Dados inválidos",
                "Verifique os campos da requisição");
        body.put("detalhes", detalhes);
        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenerico(Exception ex) {
        return ResponseEntity.status(500)
                .body(buildErro(500, "Erro interno",
                        "Ocorreu um erro inesperado. Tente novamente."));
    }

    private Map<String, Object> buildErro(int status, String erro, String mensagem) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", status);
        body.put("erro", erro);
        body.put("mensagem", mensagem);
        body.put("timestamp", LocalDateTime.now().toString());
        return body;
    }
}
