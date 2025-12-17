package com.sunnastyy.shoponline.dto;

import lombok.Builder;
import lombok.experimental.FieldNameConstants;

import java.math.BigDecimal;

@FieldNameConstants
public record ProductFilter(
        String name,
        String description,
        BigDecimal minPrice,
        BigDecimal maxPrice) {

        @Builder public ProductFilter {}
}
