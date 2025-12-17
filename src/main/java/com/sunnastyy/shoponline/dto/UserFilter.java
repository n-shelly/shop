package com.sunnastyy.shoponline.dto;

import com.sunnastyy.shoponline.database.entity.fields.Role;
import lombok.Builder;
import lombok.experimental.FieldNameConstants;

@FieldNameConstants
public record UserFilter(Integer id, String email, Role role) {
    @Builder public UserFilter {}
}
