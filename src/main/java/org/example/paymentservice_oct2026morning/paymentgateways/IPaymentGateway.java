package org.example.paymentservice_oct2026morning.paymentgateways;

public interface IPaymentGateway {
    String getPaymentLink(Long amount,String orderId,String phoneNumber, String name, String email);
}
