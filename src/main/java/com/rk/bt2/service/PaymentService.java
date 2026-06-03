package com.rk.bt2.service;

import com.rk.bt2.dto.PaymentRequest;
import com.rk.bt2.dto.PaymentResponse;

public interface PaymentService {

    PaymentResponse pay(PaymentRequest request);
}
