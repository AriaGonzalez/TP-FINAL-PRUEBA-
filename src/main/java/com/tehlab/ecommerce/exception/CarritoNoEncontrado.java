package com.tehlab.ecommerce.exception;

public class CarritoNoEncontrado extends RuntimeException {
    public CarritoNoEncontrado(String mensaje) {
        super(mensaje);
    }
}
