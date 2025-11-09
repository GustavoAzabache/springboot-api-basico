package com.me.test_springboot.exception;

public class RolNoEncontradoException extends RuntimeException {

    public RolNoEncontradoException(String message) {
        super(message);
    }
}
