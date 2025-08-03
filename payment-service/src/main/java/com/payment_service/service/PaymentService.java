package com.payment_service.service;


import com.payment_service.model.Type;

public interface PaymentService {
    Type submitPayment(String paymentInfo);
}
