package com.sunnastyy.shoponline.service;

import com.sunnastyy.shoponline.database.repositories.FilterOrderRepositoryImpl;
import com.sunnastyy.shoponline.database.repositories.OrderProductRepository;
import com.sunnastyy.shoponline.database.repositories.OrderRepository;
import com.sunnastyy.shoponline.database.entity.OrderProduct;
import com.sunnastyy.shoponline.database.entity.fields.Status;
import com.sunnastyy.shoponline.dto.OrderCreateEditDto;
import com.sunnastyy.shoponline.dto.OrderFilter;
import com.sunnastyy.shoponline.dto.OrderProductCreateEditDto;
import com.sunnastyy.shoponline.dto.OrderReadDto;
import com.sunnastyy.shoponline.mapper.OrderCreateEditMapper;
import com.sunnastyy.shoponline.mapper.OrderProductCreateEditMapper;
import com.sunnastyy.shoponline.mapper.OrderReadMapper;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final OrderReadMapper orderReadMapper;
    private final OrderCreateEditMapper orderCreateEditMapper;
    private final OrderRepository orderRepository;
    private final OrderProductRepository orderProductRepository;
    private final OrderProductCreateEditMapper orderProductCreateEditMapper;

    public Page<OrderReadDto> findAll(OrderFilter filter, Pageable pageable) {
        Predicate predicate = FilterOrderRepositoryImpl.buildPredicate(filter);
        return orderRepository.findAll(predicate, pageable)
                .map(orderReadMapper::map);
    }

    public Page<OrderReadDto> findAllByUserId(Integer id, OrderFilter filter, Pageable pageable) {
        OrderFilter newFilter = OrderFilter.copyWithNewClientId(id, filter);
        return findAll(newFilter, pageable);
    }

    public Optional<OrderReadDto> findById(Long id) {
        return orderRepository.findById(id)
                .map(orderReadMapper::map);
    }

    @Transactional
    public OrderReadDto create(Integer clientId) {
        OrderCreateEditDto orderDto = new OrderCreateEditDto(
                LocalDateTime.now(),
                Status.OPEN,
                clientId,
                new ArrayList<>()
        );
        return Optional.of(orderDto)
                .map(orderCreateEditMapper::map)
                .map(orderRepository::save)
                .map(orderReadMapper::map)
                .orElseThrow();
    }

    @Transactional
    public OrderReadDto create(OrderCreateEditDto orderDto) {
        return Optional.of(orderDto)
                .map(orderCreateEditMapper::map)
                .map(orderRepository::save)
                .map(orderReadMapper::map)
                .orElseThrow();
    }


    @Transactional
    public Optional<OrderReadDto> update(Long id, OrderCreateEditDto orderDto) {
        return orderRepository.findById(id)
                .map(order -> orderCreateEditMapper.map(orderDto, order))
                .map(orderRepository::saveAndFlush)
                .map(orderReadMapper::map);
    }

    @Transactional
    public boolean delete(Long id) {
        return orderRepository.findById(id)
                .map(entity -> {
                    orderRepository.delete(entity);
                    orderRepository.flush();
                    return true;
                })
                .orElse(false);
    }

    @Transactional
    public Optional<OrderReadDto> addOrderProduct(OrderProductCreateEditDto orderProductDto) {
        OrderProduct product = orderProductCreateEditMapper.map(orderProductDto);
        return Optional.of(orderProductRepository.save(product))
                .flatMap(orderProduct ->
                    Optional.of(orderProduct.getOrder())
                    .map(order -> {
                        order.addOrderProduct(orderProduct);
                        orderRepository.saveAndFlush(order);
                        return order;
                    })
                    .map(orderReadMapper::map)
                );
    }
}
