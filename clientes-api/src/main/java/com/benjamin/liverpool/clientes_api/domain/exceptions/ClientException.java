package com.benjamin.liverpool.clientes_api.domain.exceptions;

import com.benjamin.liverpool.clientes_api.domain.models.Client;

public class ClientException extends RuntimeException {
    public ClientException(String message) {
        super(message);
    }
}
