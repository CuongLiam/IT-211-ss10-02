package com.rk.bt2.controller;

import com.rk.bt2.dto.PaymentRequest;
import com.rk.bt2.dto.PaymentResponse;
import com.rk.bt2.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public PaymentResponse pay(
            @Valid @RequestBody PaymentRequest request
    ) {

        log.info(
                "Received payment request: orderId={}, userId={}, amount={}",
                request.getOrderId(),
                request.getUserId(),
                request.getAmount()
        );

        return paymentService.pay(request);
    }
}
