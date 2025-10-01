package com.pruebatecnica.biblioteca_backend.excepciones;

public class OperacionInvalidaExcepcion extends RuntimeException {
    public OperacionInvalidaExcepcion(String message) {
        super(message);
    }
}
