package com.arka.arka0003.infrastructure.adapter.in.web.mapper;

import com.arka.arka0003.domain.model.Order;
import com.arka.arka0003.domain.model.Product;
import com.arka.arka0003.infrastructure.adapter.in.web.dto.OrderDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderWebMapper {

    public OrderDto toDto(Order domain) {
        if (domain == null) {
            return null;
        }

        OrderDto dto = new OrderDto();
        dto.setId(domain.getId());
        dto.setCustomerId(domain.getCliente() != null ? domain.getCliente().getId() : null);
        dto.setDate(domain.getFecha() != null ? domain.getFecha().toString() : null);
        dto.setTotal(domain.getTotal() != null ? domain.getTotal().toString() : null);

        if (domain.getProductos() != null) {
            Long[] productIds = domain.getProductos().stream()
                    .map(Product::getId)
                    .toArray(Long[]::new);
            dto.setProductIds(productIds);
        } else {
            dto.setProductIds(new Long[0]);
        }

        return dto;
    }

    public Order toDomain(OrderDto dto){
        if (dto == null) {
            return null;
        }

        Order order = new Order();
        order.setId(dto.getId());
        // Note: Setting cliente, fecha, total, and productos would require additional data fetching
        // which is not handled in this simple mapping. This is a placeholder.

        return order;
    }

    public List<OrderDto> toDtoList(List<Order> domainList){
        return domainList.stream().map(this::toDto).toList();
    }
}
