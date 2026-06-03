package com.rk.bt2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAccountRequest {

    @NotNull(message = "User ID must not be null")
    private Long userId;

    @NotNull(message = "Balance must not be null")
    @Min(value = 0, message = "Balance must not be negative")
    private Double balance;
}
