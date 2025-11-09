package com.me.test_springboot.exception;

public class TareaNoEncontradaException extends RuntimeException {

    public TareaNoEncontradaException(String message) {
        super(message);
    }
}
