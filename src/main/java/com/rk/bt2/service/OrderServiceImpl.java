package com.rk.bt2.service;

import com.rk.bt2.dto.CreateOrderRequest;
import com.rk.bt2.dto.OrderResponse;
import com.rk.bt2.entity.Order;
import com.rk.bt2.entity.User;
import com.rk.bt2.repository.OrderRepository;
import com.rk.bt2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final UserRepository userRepository;

    private final OrderRepository orderRepository;

    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {

        log.info(
                "Start create order: userId={}, totalAmount={}",
                request.getUserId(),
                request.getTotalAmount()
        );

        try {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn("Create order failed: user not found, userId={}", request.getUserId());
                        return new RuntimeException("User not found");
                    });

            Order order = Order.builder()
                    .user(user)
                    .totalAmount(request.getTotalAmount())
                    .status("PENDING")
                    .build();

            Order savedOrder = orderRepository.save(order);

            log.info(
                    "Create order successfully: orderId={}, userId={}, totalAmount={}, status={}",
                    savedOrder.getId(),
                    savedOrder.getUser().getId(),
                    savedOrder.getTotalAmount(),
                    savedOrder.getStatus()
            );

            return OrderResponse.builder()
                    .id(savedOrder.getId())
                    .userId(savedOrder.getUser().getId())
                    .totalAmount(savedOrder.getTotalAmount())
                    .status(savedOrder.getStatus())
                    .build();
        } catch (RuntimeException e) {
            if ("User not found".equals(e.getMessage())) {
                throw e;
            }

            log.error(
                    "System error while creating order: userId={}, totalAmount={}",
                    request.getUserId(),
                    request.getTotalAmount(),
                    e
            );

            throw e;
        }
    }
}
