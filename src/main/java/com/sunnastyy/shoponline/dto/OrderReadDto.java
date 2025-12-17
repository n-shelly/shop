package com.sunnastyy.shoponline.dto;

import com.sunnastyy.shoponline.database.entity.fields.Status;
import lombok.Value;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDateTime;
import java.util.List;

@Value
@FieldNameConstants
public class OrderReadDto {

    Long id;
    LocalDateTime createdAt;
    Status status;
    Integer clientId;
    List<OrderProductReadDto> orderProducts;
}
