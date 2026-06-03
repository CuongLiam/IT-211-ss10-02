package com.rk.bt2.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {

    private Long orderId;

    private Long userId;

    private Double paidAmount;

    private Double remainingBalance;

    private String orderStatus;

    private String message;
}
