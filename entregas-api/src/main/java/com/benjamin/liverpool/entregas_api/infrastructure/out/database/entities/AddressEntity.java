package com.benjamin.liverpool.entregas_api.infrastructure.out.database.entities;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "direcciones")
@CompoundIndex(
        name = "uk_orderRef_userId",
        def = "{'orderRef': 1, 'userId': 1}",
        unique = true
)
public class AddressEntity {
    @Id
    private String id;
    private String userId;
    private String address;
    private String orderRef;
}
