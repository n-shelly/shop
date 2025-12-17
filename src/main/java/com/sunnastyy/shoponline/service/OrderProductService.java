package com.sunnastyy.shoponline.service;

import com.sunnastyy.shoponline.database.repositories.OrderProductRepository;
import com.sunnastyy.shoponline.database.entity.Order;
import com.sunnastyy.shoponline.dto.OrderProductCreateEditDto;
import com.sunnastyy.shoponline.dto.OrderProductReadDto;
import com.sunnastyy.shoponline.mapper.OrderProductCreateEditMapper;
import com.sunnastyy.shoponline.mapper.OrderProductReadMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderProductService {

    private final OrderProductReadMapper orderProductReadMapper;
    private final OrderProductCreateEditMapper orderProductCreateEditMapper;
    private final OrderProductRepository orderProductRepository;

    @Transactional
    public OrderProductReadDto create(OrderProductCreateEditDto orderProductDto) {
        return Optional.of(orderProductDto)
                .map(orderProductCreateEditMapper::map)
                .map(orderProductRepository::save)
                .map(orderProductReadMapper::map)
                .orElseThrow();
    }


    @Transactional
    public Optional<OrderProductReadDto> update(Long id, OrderProductCreateEditDto orderProductDto) {
        return orderProductRepository.findById(id)
                .map(orderProduct -> orderProductCreateEditMapper.map(orderProductDto, orderProduct))
                .map(orderProductRepository::saveAndFlush)
                .map(orderProductReadMapper::map);
    }

    @Transactional
    public boolean delete(Long id) {
        return orderProductRepository.findById(id)
                .map(entity -> {
                    Order order = entity.getOrder();
                    orderProductRepository.delete(entity);
                    orderProductRepository.flush();
                    return true;
                })
                .orElse(false);
    }
}
