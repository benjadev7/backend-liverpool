package com.benjamin.liverpool.entregas_api.infrastructure.in.dto;

import jakarta.validation.constraints.NotEmpty;

public record DeliveryRequest(
        @NotEmpty
        String userId,
        @NotEmpty
        String address,
        @NotEmpty
        String orderRef
) {
}
