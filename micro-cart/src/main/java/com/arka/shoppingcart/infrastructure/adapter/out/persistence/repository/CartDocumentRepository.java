package com.arka.shoppingcart.infrastructure.adapter.out.persistence.repository;

import com.arka.shoppingcart.infrastructure.adapter.out.persistence.document.CartDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;


public interface CartDocumentRepository extends ReactiveMongoRepository<CartDocument,String> {
}
