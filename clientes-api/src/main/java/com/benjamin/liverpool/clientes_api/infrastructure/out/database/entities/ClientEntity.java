package com.benjamin.liverpool.clientes_api.infrastructure.out.database.entities;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Getter
@Setter
@Document(collection = "clientes")
public class ClientEntity {
    @Id
    private String id;
    private String userId;
    @Field(name = "nombre")
    private String name;
    @Field(name = "apellido_paterno")
    private String firstName;
    @Field(name = "apellido_materno")
    private String lastName;
    @Indexed(unique = true)
    @Field(name = "correo_electronico")
    private String email;
}
