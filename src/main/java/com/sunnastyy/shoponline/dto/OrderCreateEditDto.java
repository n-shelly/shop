package com.sunnastyy.shoponline.dto;

import com.sunnastyy.shoponline.database.entity.OrderProduct;
import com.sunnastyy.shoponline.database.entity.fields.Status;
import lombok.Value;
import lombok.experimental.FieldNameConstants;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Value
@FieldNameConstants
public class OrderCreateEditDto {

    @NotNull
    @DateTimeFormat(pattern = "uuuu-MM-dd'T'HH:mm:ss.SSSSSS")
    LocalDateTime createdAt;

    @NotNull
    Status status;

    @NotNull
    Integer clientId;

    List<OrderProduct> orderProducts;
}
