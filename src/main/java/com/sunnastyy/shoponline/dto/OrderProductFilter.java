package com.sunnastyy.shoponline.dto;

import lombok.Builder;
import lombok.experimental.FieldNameConstants;

import java.math.BigDecimal;

@Builder
@FieldNameConstants
public record OrderProductFilter(

        Long id,
        Integer quantity,
        BigDecimal minTotalPrice,
        BigDecimal maxTotalPrice,
        String name,
        String description,
        BigDecimal minPrice,
        BigDecimal maxPrice) {
}
