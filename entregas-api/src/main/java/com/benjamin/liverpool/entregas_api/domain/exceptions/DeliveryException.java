package com.benjamin.liverpool.entregas_api.domain.exceptions;

public class DeliveryException extends RuntimeException {
    private final int status;

    public DeliveryException(int status, String message) {
        super(message);
        this.status = status;
    }

    public int getStatus() {
        return this.status;
    }
}
