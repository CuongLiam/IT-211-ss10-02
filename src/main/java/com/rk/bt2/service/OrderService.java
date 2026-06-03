package com.rk.bt2.service;

import com.rk.bt2.dto.CreateOrderRequest;
import com.rk.bt2.dto.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest request);
}
