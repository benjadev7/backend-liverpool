package com.benjamin.liverpool.pedidos_api.infrastructure.in.controller;

import com.benjamin.liverpool.pedidos_api.domain.models.Order;
import com.benjamin.liverpool.pedidos_api.domain.models.OrderSearchResult;
import com.benjamin.liverpool.pedidos_api.domain.ports.in.OrderUserCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Pedidos", description = "Consulta y búsqueda de pedidos")
public class OrdersController {
    private final OrderUserCase orderUserCase;

    @Operation(summary = "Obtener los pedidos de un usuario",
            description = "Combina los datos de los servicios externos /pedidos e /items para retornar "
                    + "los pedidos asociados a un userId.")
    @GetMapping(path = "/user/{userId}")
    public ResponseEntity<?> creteOrder(
            @PathVariable(name = "userId")
            @NotBlank
            String userId
    ) {
        List<Order> orders = orderUserCase.findOrdersByUserId(userId);

        return ResponseEntity.ok().body(orders);
    }

    @Operation(summary = "Buscar pedidos por texto libre (type-ahead)",
            description = "Filtra pedidos por orderRef, orderStatus o storeName, y también por el "
                    + "displayName de sus items. La búsqueda ignora acentos, mayúsculas, comas y "
                    + "tolera errores mínimos de ortografía.")
    @GetMapping(path = "/search")
    public ResponseEntity<?> searchOrders(
            @Parameter(description = "Texto de búsqueda", example = "guadalaj")
            @RequestParam(name = "q")
            @NotBlank
            String query
    ) {
        List<OrderSearchResult> results = orderUserCase.searchOrders(query);

        return ResponseEntity.ok().body(results);
    }

}
