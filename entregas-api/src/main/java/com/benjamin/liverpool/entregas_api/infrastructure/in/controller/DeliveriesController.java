package com.benjamin.liverpool.entregas_api.infrastructure.in.controller;

import com.benjamin.liverpool.entregas_api.application.services.DeliveryService;
import com.benjamin.liverpool.entregas_api.domain.models.Delivery;
import com.benjamin.liverpool.entregas_api.domain.ports.in.DeliveryUserCase;
import com.benjamin.liverpool.entregas_api.infrastructure.in.dto.DeliveryRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/entregas")
@RequiredArgsConstructor
@Validated
@Tag(name = "Entregas", description = "Gestión de direcciones de entrega asociadas a pedidos")
public class DeliveriesController {
    private final DeliveryUserCase deliveryUserCase;

    @Operation(summary = "Registrar una dirección de entrega para un pedido")
    @PostMapping
    public ResponseEntity<?> createDelivery(
            @RequestBody
            @Valid
            DeliveryRequest deliveryRequest
            ) {

        Delivery delivery = new Delivery();
        delivery.setAddress(deliveryRequest.address());
        delivery.setOrderRef(deliveryRequest.orderRef());
        delivery.setUserId(deliveryRequest.userId());

        Delivery deliveryCreated = deliveryUserCase.makeDelivery(delivery);

        return ResponseEntity.status(HttpStatus.CREATED).body(deliveryCreated);
    }

    @Operation(summary = "Buscar direcciones de entrega de un usuario")
    @GetMapping(path = "/user/{userId}")
    public ResponseEntity<?> searchAddress(
            @PathVariable(name = "userId")
            @NotBlank
            String userId
    ) {

        List<Delivery> addresses = deliveryUserCase.searchAddress(userId);

        return ResponseEntity.ok().body(addresses);
    }

    @Operation(summary = "Eliminar una dirección de entrega")
    @DeleteMapping(path = "/{addressId}")
    public ResponseEntity<?> deleteAddress(
            @PathVariable(name = "addressId")
            @NotBlank
            String addressId
    ) {
        Delivery deliveryDel = deliveryUserCase.deleteDelivery(addressId);

        return ResponseEntity.status(HttpStatus.OK).body(deliveryDel);
    }
}
