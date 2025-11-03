package com.arka.shoppingcart.infrastructure.config;

import com.arka.shoppingcart.application.usecase.CartApplicationService;
import com.arka.shoppingcart.domain.port.in.CartUseCase;
import com.arka.shoppingcart.domain.port.out.CartRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration{

    @Bean
    public CartUseCase cartUseCase(CartRepositoryPort cartRepository) {
        return new CartApplicationService(cartRepository);
    }
}
