package com.sunnastyy.shoponline.dto;

import lombok.Value;
import lombok.experimental.FieldNameConstants;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Value
@FieldNameConstants
public class OrderProductCreateEditDto {

    @NotNull
    Long orderId;

    @NotNull
    Long productId;

    @NotNull
    @Min(0)
    Integer quantity;
}
