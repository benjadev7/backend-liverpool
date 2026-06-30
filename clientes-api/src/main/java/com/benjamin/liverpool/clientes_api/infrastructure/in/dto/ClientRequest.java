package com.benjamin.liverpool.clientes_api.infrastructure.in.dto;

public record ClientRequest(
        String name,
        String firstName,
        String lastName,
        String email) {}

