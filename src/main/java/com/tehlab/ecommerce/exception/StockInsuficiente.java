package com.tehlab.ecommerce.exception;

public class StockInsuficiente extends RuntimeException {

    public StockInsuficiente(String mensaje) {
        super(mensaje);
    }
}