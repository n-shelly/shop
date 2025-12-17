package com.sunnastyy.shoponline.mapper;

import com.sunnastyy.shoponline.database.entity.Order;
import com.sunnastyy.shoponline.dto.OrderReadDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderReadMapper implements Mapper<Order, OrderReadDto>{

    private final OrderProductReadMapper orderProductReadMapper;

    @Override
    public OrderReadDto map(Order object) {
        return new OrderReadDto(
                object.getId(),
                object.getCreatedAt(),
                object.getStatus(),
                object.getUser().getId(),
                object.getOrderProducts().stream()
                        .map(orderProductReadMapper::map)
                        .toList()
        );
    }
}
