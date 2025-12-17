package com.sunnastyy.shoponline.mapper;

import com.sunnastyy.shoponline.database.repositories.ProductRepository;
import com.sunnastyy.shoponline.database.repositories.OrderRepository;
import com.sunnastyy.shoponline.database.entity.Product;
import com.sunnastyy.shoponline.database.entity.Order;
import com.sunnastyy.shoponline.database.entity.OrderProduct;
import com.sunnastyy.shoponline.dto.OrderProductCreateEditDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class OrderProductCreateEditMapper implements Mapper<OrderProductCreateEditDto, OrderProduct> {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Override
    public OrderProduct map(OrderProductCreateEditDto fromObject, OrderProduct toObject) {
        copy(fromObject, toObject);
        return toObject;
    }

    @Override
    public OrderProduct map(OrderProductCreateEditDto object) {
        OrderProduct orderProduct = new OrderProduct();
        copy(object, orderProduct);
        return orderProduct;
    }

    private void copy(OrderProductCreateEditDto object, OrderProduct orderProduct) {
        Optional<Order> maybeOrder = orderRepository.findById(object.getOrderId());
        Optional<Product> maybeProduct = productRepository.findById(object.getProductId());
        orderProduct.setOrder(maybeOrder.orElseThrow());
        Product product = maybeProduct.orElseThrow();
        orderProduct.setProduct(product);
        orderProduct.setQuantity(object.getQuantity());
    }
}
