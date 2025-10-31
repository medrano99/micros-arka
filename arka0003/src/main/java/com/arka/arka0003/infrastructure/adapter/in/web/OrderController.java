package com.arka.arka0003.infrastructure.adapter.in.web;

import com.arka.arka0003.domain.model.Order;
import com.arka.arka0003.domain.port.in.OrderUseCase;
import com.arka.arka0003.infrastructure.adapter.in.web.dto.OrderDto;
import com.arka.arka0003.infrastructure.adapter.in.web.mapper.OrderWebMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/ordenes")
@RequiredArgsConstructor
public class OrderController {

    private final OrderUseCase orderUseCase;
    private final OrderWebMapper orderWebMapper;

    @GetMapping
    public ResponseEntity<List<OrderDto>> getAllOrders(){
        List<Order> orders= orderUseCase.getAllOrders();
        List<OrderDto> ordersDto = orders.stream()
                .map(orderWebMapper::toDto)
                .toList();
        return ResponseEntity.ok().body(ordersDto);
    }
}