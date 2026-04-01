package com.pranav.scheme.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateUserRequest {

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    @Min(1)
    private Integer age;

    @NotBlank
    private String category;

    @NotNull
    @PositiveOrZero
    private Double income;

    @NotBlank
    private String state;
}
