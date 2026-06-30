package com.benjamin.liverpool.pedidos_api.domain.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Client {
    private String id;
    private String userId;
    private String name;
    private String firstName;
    private String lastName;
    private String email;
}
