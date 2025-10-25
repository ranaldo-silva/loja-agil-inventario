package br.com.lojaagil.inventario.exception;

public class CategoriaDuplicadaException extends RuntimeException {
    public CategoriaDuplicadaException(String message) {
        super(message);
    }
}