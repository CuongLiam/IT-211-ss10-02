package com.rk.bt2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderRequest {

    @NotNull(message = "User ID must not be null")
    private Long userId;

    @NotNull(message = "Total amount must not be null")
    @Min(value = 1, message = "Total amount must be greater than 0")
    private Double totalAmount;
}
