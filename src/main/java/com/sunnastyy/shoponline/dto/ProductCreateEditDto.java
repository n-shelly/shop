package com.sunnastyy.shoponline.dto;

import lombok.Value;
import lombok.experimental.FieldNameConstants;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Value
@FieldNameConstants
public class ProductCreateEditDto {

    @Size(max = 128)
    @NotBlank
    @NotNull
    String name;

    @Size(max = 255)
    String description;

    @NotNull
    BigDecimal price;
}
