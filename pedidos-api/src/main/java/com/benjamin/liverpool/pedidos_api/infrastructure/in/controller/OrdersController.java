package com.benjamin.liverpool.pedidos_api.infrastructure.in.controller;

import com.benjamin.liverpool.pedidos_api.domain.models.Order;
import com.benjamin.liverpool.pedidos_api.domain.ports.in.OrderUserCase;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/pedidos")
@Validated
@AllArgsConstructor
public class OrdersController {
    private final OrderUserCase orderUserCase;

    @GetMapping(path = "/user/{userId}")
    public ResponseEntity<?> creteOrder(
            @PathVariable(name = "userId")
            @NotBlank
            String userId
    ) {
        List<Order> orders = orderUserCase.findOrdersByUserId(userId);

        return ResponseEntity.ok().body(orders);
    }


}
