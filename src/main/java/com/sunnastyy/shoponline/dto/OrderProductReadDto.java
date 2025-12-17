package com.sunnastyy.shoponline.dto;

import lombok.Value;
import lombok.experimental.FieldNameConstants;

@Value
@FieldNameConstants
public class OrderProductReadDto {

    Long id;
    Long orderId;
    ProductReadDto product;
    Integer quantity;
}
