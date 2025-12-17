package com.sunnastyy.shoponline.mapper;

import com.sunnastyy.shoponline.database.repositories.UserRepository;
import com.sunnastyy.shoponline.database.entity.Order;
import com.sunnastyy.shoponline.dto.OrderCreateEditDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderCreateEditMapper implements Mapper<OrderCreateEditDto, Order> {

    private final UserRepository userRepository;

    @Override
    public Order map(OrderCreateEditDto fromObject, Order toObject) {
        copy(fromObject, toObject);
        return toObject;
    }

    @Override
    public Order map(OrderCreateEditDto object) {
        Order order = new Order();
        copy(object, order);
        return order;
    }

    private void copy(OrderCreateEditDto object, Order order) {
        order.setCreatedAt(object.getCreatedAt());
        order.setStatus(object.getStatus());
        if (object.getClientId() != null) {
            order.setUser(userRepository.findById(object.getClientId()).orElseThrow());
        }
        if (object.getOrderProducts() != null) {
            order.addOrderProducts(object.getOrderProducts());
        }
    }
}
