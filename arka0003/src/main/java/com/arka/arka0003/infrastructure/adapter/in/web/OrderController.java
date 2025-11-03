package com.arka.arka0003.infrastructure.adapter.in.web;

import com.arka.arka0003.domain.model.Order;
import com.arka.arka0003.domain.port.in.OrderUseCase;
import com.arka.arka0003.infrastructure.adapter.in.web.dto.OrderDto;
import com.arka.arka0003.infrastructure.adapter.in.web.mapper.OrderWebMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordenes")
@RequiredArgsConstructor
public class OrderController {

    private final OrderUseCase orderUseCase;
    private final OrderWebMapper mapper;

    @GetMapping
    public ResponseEntity<List<OrderDto>> getAllOrders(){
        List<Order> orders= orderUseCase.getAllOrders();
        List<OrderDto> dtoOrders = mapper.toDtoList(orders);
        return ResponseEntity.ok().body(dtoOrders);
    }

    @PostMapping()
    public ResponseEntity<OrderDto> createOrder(@RequestBody OrderDto orderDto){
        Order newOrder = orderUseCase.createOrder(mapper.toDomain(orderDto));
        OrderDto dtoOrder = mapper.toDto(newOrder);
        return ResponseEntity.ok().body(dtoOrder);
    }


}