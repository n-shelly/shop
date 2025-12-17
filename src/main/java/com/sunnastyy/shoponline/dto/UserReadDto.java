package com.sunnastyy.shoponline.dto;

import com.sunnastyy.shoponline.database.entity.fields.Role;
import lombok.Value;
import lombok.experimental.FieldNameConstants;

import java.util.List;


@Value
@FieldNameConstants
public class UserReadDto {

    Integer id;
    String email;
    String password;
    Role role;
    List<OrderReadDto> orders;
}
