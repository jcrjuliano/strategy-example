package com.example.strategy_example.service;

import org.springframework.stereotype.Service;

@Service
public class CreditStrategy implements Payment {
    private final String PAYMENT_TYPE = "CREDIT";


    @Override
    public boolean verify(String paymentType) {
        return paymentType.equals(PAYMENT_TYPE);
    }

    @Override
    public String execute() {
        return "pagando com crédito";
    }
}
