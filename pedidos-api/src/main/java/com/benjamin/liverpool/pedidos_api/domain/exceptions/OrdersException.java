package com.benjamin.liverpool.pedidos_api.domain.exceptions;

public class OrdersException extends RuntimeException {
    private final int status;

    public OrdersException(int status, String message) {
        super(message);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}
