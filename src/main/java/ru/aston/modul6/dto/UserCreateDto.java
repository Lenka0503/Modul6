package ru.aston.modul6.dto;

import jakarta.validation.constraints.*;

public record UserCreateDto(
        @NotBlank
        String name,

        @Email
        @NotBlank
        String email,

        @Min(0)
        @Max(120)
        Integer age
) {
}
