package com.benjamin.liverpool.entregas_api.domain.models;

import lombok.Data;

@Data
public class Delivery {
    private String id;
    private String userId;
    private String orderRef;
    private String address;
}
