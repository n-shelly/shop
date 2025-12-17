package com.sunnastyy.shoponline.mapper;

import com.sunnastyy.shoponline.database.entity.OrderProduct;
import com.sunnastyy.shoponline.dto.OrderProductReadDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderProductReadMapper implements Mapper<OrderProduct, OrderProductReadDto> {

    private final ProductReadMapper productReadMapper;

    @Override
    public OrderProductReadDto map(OrderProduct object) {
        return new OrderProductReadDto(
                object.getId(),
                object.getOrder().getId(),
                productReadMapper.map(object.getProduct()),
                object.getQuantity()
        );
    }
}
