package org.example.paymentservice_oct2026morning.controllers;

import org.example.paymentservice_oct2026morning.dtos.GeneratePaymentLinkRequestDto;
import org.example.paymentservice_oct2026morning.services.IPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    @Autowired
    private IPaymentService paymentService;

    @PostMapping("/payment")
    public String generatePaymentLink(@RequestBody GeneratePaymentLinkRequestDto generatePaymentLinkRequestDto) {
        return paymentService.getPaymentLink(generatePaymentLinkRequestDto.getAmount(),
                generatePaymentLinkRequestDto.getOrderId(),
                generatePaymentLinkRequestDto.getPhoneNumber(),
                generatePaymentLinkRequestDto.getName(),
                generatePaymentLinkRequestDto.getEmail());

    }
}
