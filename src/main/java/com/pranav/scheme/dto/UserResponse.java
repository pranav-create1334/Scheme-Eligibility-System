package com.pranav.scheme.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String category;
    private Double income;
    private String state;
}