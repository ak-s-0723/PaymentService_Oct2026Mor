package org.example.paymentservice_oct2026morning.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GeneratePaymentLinkRequestDto {
    Long amount;
    String orderId;
    String phoneNumber;
    String name;
    String email;
}
