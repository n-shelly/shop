package com.sunnastyy.shoponline.dto;

import com.sunnastyy.shoponline.database.entity.fields.Role;
import lombok.Value;
import lombok.experimental.FieldNameConstants;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Value
@FieldNameConstants
public class UserCreateEditDto {

    @Size(max = 128)
    @Email
    @NotNull
    @NotBlank
    String email;


    @Size(max = 128)
    @NotBlank
    @NotNull
    String rawPassword;

    @NotNull
    Role role;
}
