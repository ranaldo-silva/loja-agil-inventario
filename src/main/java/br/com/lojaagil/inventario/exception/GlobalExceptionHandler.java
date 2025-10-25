package br.com.lojaagil.inventario.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Justificativa:
     * Trata o Cenário de Aceite CA-03 (Categoria Inexistente).
     * Retorna 404 Not Found, como sugerido.
     */
    @ExceptionHandler(CategoriaNaoEncontradaException.class)
    public ResponseEntity<Map<String, String>> handleCategoriaNaoEncontrada(CategoriaNaoEncontradaException ex) {
        Map<String, String> erro = Map.of("erro", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    /**
     * Justificativa:
     * Trata o Cenário de Aceite CA-02 (Categoria Duplicada).
     * Retorna 409 Conflict, como sugerido (conflito de estado).
     */
    @ExceptionHandler(CategoriaDuplicadaException.class)
    public ResponseEntity<Map<String, String>> handleCategoriaDuplicada(CategoriaDuplicadaException ex) {
        Map<String, String> erro = Map.of("erro", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    /**
     * Justificativa:
     * Trata todas as violações do @Valid (NotBlank, NotNull, PositiveOrZero).
     * Retorna 400 Bad Request com uma lista clara de erros para o front-end.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            erros.put(fieldName, errorMessage);
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
    }
}