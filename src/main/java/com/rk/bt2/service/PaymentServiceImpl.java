package com.rk.bt2.service;

import com.rk.bt2.dto.PaymentRequest;
import com.rk.bt2.dto.PaymentResponse;
import com.rk.bt2.entity.Order;
import com.rk.bt2.entity.User;
import com.rk.bt2.entity.UserAccount;
import com.rk.bt2.repository.OrderRepository;
import com.rk.bt2.repository.UserAccountRepository;
import com.rk.bt2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final UserRepository userRepository;

    private final UserAccountRepository userAccountRepository;

    private final OrderRepository orderRepository;

    @Override
    @Transactional
    public PaymentResponse pay(PaymentRequest request) {

        log.info(
                "Start payment: orderId={}, userId={}, amount={}",
                request.getOrderId(),
                request.getUserId(),
                request.getAmount()
        );

        try {
            if (Double.valueOf(9999).equals(request.getAmount())) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn(
                                "Payment failed: user not found, userId={}",
                                request.getUserId()
                        );
                        return new RuntimeException("User not found");
                    });

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {
                        log.warn(
                                "Payment failed: order not found, orderId={}",
                                request.getOrderId()
                        );
                        return new RuntimeException("Order not found");
                    });

            if (!order.getUser().getId().equals(user.getId())) {
                log.warn(
                        "Payment failed: order does not belong to user, orderId={}, ownerUserId={}, payerUserId={}",
                        order.getId(),
                        order.getUser().getId(),
                        user.getId()
                );

                throw new RuntimeException("Order does not belong to this user");
            }

            if ("PAID".equalsIgnoreCase(order.getStatus())) {
                log.warn(
                        "Payment failed: order already paid, orderId={}, userId={}",
                        order.getId(),
                        user.getId()
                );

                throw new RuntimeException("Order already paid");
            }

            UserAccount account = userAccountRepository.findByUserId(user.getId())
                    .orElseThrow(() -> {
                        log.warn(
                                "Payment failed: account not found, userId={}",
                                user.getId()
                        );
                        return new RuntimeException("User account not found");
                    });

            if (account.getBalance() < request.getAmount()) {
                log.warn(
                        "Payment failed: insufficient balance, userId={}, orderId={}, balance={}, amount={}",
                        user.getId(),
                        order.getId(),
                        account.getBalance(),
                        request.getAmount()
                );

                throw new RuntimeException("Insufficient balance");
            }

            if (!order.getTotalAmount().equals(request.getAmount())) {
                log.warn(
                        "Payment failed: invalid payment amount, orderId={}, expectedAmount={}, actualAmount={}",
                        order.getId(),
                        order.getTotalAmount(),
                        request.getAmount()
                );

                throw new RuntimeException("Payment amount does not match order total amount");
            }

            account.setBalance(account.getBalance() - request.getAmount());
            order.setStatus("PAID");

            UserAccount savedAccount = userAccountRepository.save(account);
            Order savedOrder = orderRepository.save(order);

            log.info(
                    "Payment successfully: orderId={}, userId={}, amount={}, remainingBalance={}, status={}",
                    savedOrder.getId(),
                    user.getId(),
                    request.getAmount(),
                    savedAccount.getBalance(),
                    savedOrder.getStatus()
            );

            return PaymentResponse.builder()
                    .orderId(savedOrder.getId())
                    .userId(user.getId())
                    .paidAmount(request.getAmount())
                    .remainingBalance(savedAccount.getBalance())
                    .orderStatus(savedOrder.getStatus())
                    .message("Payment successfully")
                    .build();
        } catch (RuntimeException e) {
            if (isBusinessException(e)) {
                throw e;
            }

            log.error(
                    "System error while processing payment: orderId={}, userId={}, amount={}",
                    request.getOrderId(),
                    request.getUserId(),
                    request.getAmount(),
                    e
            );

            throw e;
        }
    }

    private boolean isBusinessException(RuntimeException e) {

        return "User not found".equals(e.getMessage())
                || "Order not found".equals(e.getMessage())
                || "Order does not belong to this user".equals(e.getMessage())
                || "Order already paid".equals(e.getMessage())
                || "User account not found".equals(e.getMessage())
                || "Insufficient balance".equals(e.getMessage())
                || "Payment amount does not match order total amount".equals(e.getMessage());
    }
}
