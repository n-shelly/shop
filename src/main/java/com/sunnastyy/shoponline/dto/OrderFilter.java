package com.sunnastyy.shoponline.dto;

import com.sunnastyy.shoponline.database.entity.fields.Role;
import com.sunnastyy.shoponline.database.entity.fields.Status;
import lombok.Builder;
import lombok.experimental.FieldNameConstants;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@FieldNameConstants
public record OrderFilter(
        Long id,

        @DateTimeFormat(pattern = DATE_TIME_FORMAT)
        LocalDateTime afterCreatedAt,

        @DateTimeFormat(pattern = DATE_TIME_FORMAT)
        LocalDateTime beforeCreatedAt,
        Status[] statuses,
        BigDecimal minTotalPrice,
        BigDecimal maxTotalPrice,
        Integer clientId,
        String email,
        Role role,
        String name,
        String description) {

        @Builder public OrderFilter {}

        public static OrderFilter copyWithNewClientId(Integer clientId, OrderFilter filter) {
            return OrderFilter.builder()
                    .id(filter.id())
                    .afterCreatedAt(filter.afterCreatedAt())
                    .beforeCreatedAt(filter.beforeCreatedAt())
                    .statuses(filter.statuses())
                    .minTotalPrice(filter.minTotalPrice())
                    .maxTotalPrice(filter.maxTotalPrice())
                    .clientId(clientId)
                    .email(filter.email())
                    .role(filter.role())
                    .name(filter.name())
                    .description(filter.description())
                    .build();
        }

        public static final String DATE_TIME_FORMAT = "uuuu-MM-dd'T'HH:mm:ss.SSSSSS";
}
