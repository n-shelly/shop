package com.sunnastyy.shoponline.dto;

import lombok.Value;
import lombok.experimental.FieldNameConstants;

import java.math.BigDecimal;

@Value
@FieldNameConstants
public class ProductReadDto {

    Long id;
    String name;
    String description;
    BigDecimal price;
}
