package com.benjamin.liverpool.clientes_api.domain.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Client {
    private String id;
    @NotNull
    @NotEmpty
    private String userId;
    @NotEmpty
    @NotNull
    private String name;
    private String firstName;
    private String lastName;
    @Email
    private String email;
    private List<String> orders;
}
