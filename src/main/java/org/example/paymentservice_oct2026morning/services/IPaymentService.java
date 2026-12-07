package org.example.paymentservice_oct2026morning.services;

public interface IPaymentService {
    String getPaymentLink(Long amount,String orderId,String phoneNumber, String name, String email);
}
