package com.benjamin.liverpool.clientes_api.infrastructure.in.controller;

import com.benjamin.liverpool.clientes_api.domain.models.Client;
import com.benjamin.liverpool.clientes_api.domain.ports.in.ClientUserCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/api/v1/clientes")
@RequiredArgsConstructor
@Validated
@Tag(name = "Clientes", description = "Creación, consulta y actualización de clientes")
public class ClientController {
    private final ClientUserCase clientUserCase;

    @Operation(summary = "Obtener un cliente por id",
            description = "Retorna el cliente junto con el campo 'orders' calculado a partir de los "
                    + "pedidos asociados a su userId.")
    @GetMapping(path = "/{id}")
    public ResponseEntity<?> getClients(
            @PathVariable(name = "id") String idUser
    ) {

        Client clientFound = clientUserCase.findClient(idUser);

        return ResponseEntity.status(HttpStatus.OK).body(clientFound);
    }

    @Operation(summary = "Crear un cliente")
    @PostMapping
    public ResponseEntity<?> createClient(
            @RequestBody @Valid Client clientRequest
            ) {
        Client clientSaved = clientUserCase.createClient(clientRequest);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clientSaved);
    }

    @Operation(summary = "Actualizar un cliente existente")
    @PutMapping(path = "/{id}")
    public ResponseEntity<?> updateClient(
            @PathVariable(name = "id")
            @NotBlank
            @Size(min = 5, max = 25)
            String idUser,
            @RequestBody @Valid Client request
    ) {

        Client clientUpdated = clientUserCase.updateClient(idUser, request);

        return ResponseEntity.status(HttpStatus.OK)
                .body(clientUpdated);
    }

    @Operation(summary = "Eliminar un cliente por id")
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<?> deleteClient(
            @PathVariable(name = "id")
            @NotBlank
            @Size(min = 5, max = 25)
            String idUser
    ) {
        Client clientDeleted = clientUserCase.deleteClient(idUser);

        return ResponseEntity.status(HttpStatus.OK).body(clientDeleted);
    }

    @Operation(summary = "Listar todos los clientes")
    @GetMapping
    public ResponseEntity<?> findAll() {
        List<Map<String, Object>> userList = clientUserCase.findAll().stream()
                .map(u -> {
                    Map<String, Object> mapRes = new HashMap<>();
                    mapRes.put("_id", u.getId());
                    mapRes.put("email", u.getEmail());
                    mapRes.put("name", u.getName());
                    mapRes.put("userId", u.getUserId());
                    return mapRes;
                })
                .toList();

        return ResponseEntity.ok().body(userList);
    }
}
