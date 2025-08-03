package com.payment_service.controller;

import com.payment_service.model.Type;
import com.payment_service.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/payment-service")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public Type submitPayment(@RequestBody  String paymentInfo) {
        return paymentService.submitPayment(paymentInfo);
    }
}
