package com.jmgr.first.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record User(
        @NotBlank String name,
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotNull @PositiveOrZero Integer age,
        @NotBlank @Email String email) {
}
