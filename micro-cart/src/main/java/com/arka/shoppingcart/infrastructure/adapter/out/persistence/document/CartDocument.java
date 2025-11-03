package com.arka.shoppingcart.infrastructure.adapter.out.persistence.document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "carts")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class CartDocument {
    @Id
    private String id;
    private String userId;
    private String status;

}
