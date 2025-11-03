package com.arka.shoppingcart;

import com.mongodb.client.MongoClient;

import com.mongodb.client.MongoClients;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.config.AbstractReactiveMongoConfiguration;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

@SpringBootApplication
@EnableReactiveMongoRepositories
public class CartApplication extends AbstractReactiveMongoConfiguration {

    @Bean
    public MongoClient mongoClient(){
        return MongoClients.create();

    }

    @Override
    protected String getDatabaseName() {
        return "shopping-cart-db";
    }

    public static void main(String[] args) {
        SpringApplication.run(CartApplication.class, args);
    }
}
