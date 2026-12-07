package org.example.paymentservice_oct2026morning.services;

import org.example.paymentservice_oct2026morning.paymentgateways.IPaymentGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService implements IPaymentService {

    @Autowired
    private IPaymentGateway paymentGateway;

    @Override
    public String getPaymentLink(Long amount,String orderId,String phoneNumber, String name, String email) {
        return paymentGateway.getPaymentLink(amount, orderId, phoneNumber, name, email);
    }
}
