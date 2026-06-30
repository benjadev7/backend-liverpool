package com.benjamin.liverpool.entregas_api.domain.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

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
