package com.guilhermedilio.tasklist.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
  // 1. Trata os erros das anotações @NotBlank, @Size do DTO (Erro 400)
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
    Map<String, String> errors = new HashMap<>();

    ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
    );

    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
  }

  // 2. Trata erros genéricos de Banco de Dados ou Servidor (Erro 500)
  @ExceptionHandler(Exception.class)
  public ResponseEntity<String> handleGenericExceptions(Exception ex) {
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("Ocorreu um erro interno no servidor. Tente novamente mais tarde.");
  }

  // 3. Trata erro de tarefa não encontrada
  @ExceptionHandler(TaskNotFoundException.class)
  public ResponseEntity<String> handleTarefaNotFound(TaskNotFoundException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
  }
}
