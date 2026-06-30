package com.benjamin.liverpool.pedidos_api.infrastructure.in.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/pedidos")
public class OrdersController {

    @PostMapping
    public ResponseEntity<?> creteOrder() {
        return ResponseEntity.ok().build();
    }


}
