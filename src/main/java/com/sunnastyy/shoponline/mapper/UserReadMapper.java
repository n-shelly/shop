package com.sunnastyy.shoponline.mapper;

import com.sunnastyy.shoponline.database.entity.User;
import com.sunnastyy.shoponline.dto.UserReadDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserReadMapper implements Mapper<User, UserReadDto> {

    private final OrderReadMapper orderReadMapper;

    @Override
    public UserReadDto map(User object) {
        return new UserReadDto(
                object.getId(),
                object.getEmail(),
                object.getPassword(),
                object.getRole(),
                object.getOrders().stream()
                        .map(orderReadMapper::map)
                        .toList()
        );
    }
}
