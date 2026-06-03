package com.rk.bt2.controller;

import com.rk.bt2.dto.CreateOrderRequest;
import com.rk.bt2.dto.OrderResponse;
import com.rk.bt2.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderResponse createOrder(
            @Valid @RequestBody CreateOrderRequest request
    ) {

        log.info(
                "Received create order request: userId={}, totalAmount={}",
                request.getUserId(),
                request.getTotalAmount()
        );

        return orderService.createOrder(request);
    }
}
