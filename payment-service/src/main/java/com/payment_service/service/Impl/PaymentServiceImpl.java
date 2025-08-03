package com.payment_service.service.Impl;

import com.payment_service.model.Failure;
import com.payment_service.model.Success;
import com.payment_service.model.Type;
import com.payment_service.service.PaymentService;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final RestTemplate restTemplate;
    private static final String SERVICE_NAME = "payment-service";
    private static final String PAYMENT_PROCESSOR_URL = "http://localhost:1010/api/v1/processor-payment";

    public PaymentServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @RateLimiter(name = SERVICE_NAME, fallbackMethod = "fallbackMethod")
    public Type submitPayment(String paymentInfo)
    {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(paymentInfo, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                PAYMENT_PROCESSOR_URL,
                HttpMethod.POST,
                entity,
                String.class);

        Success success = new Success(response.getBody());
        return success;

    }

    private Type fallbackMethod(RequestNotPermitted requestNotPermitted) {
        return new Failure("Payment service does not permit further calls");
    }
}
