package com.example.strategy_example.service;

import org.springframework.stereotype.Service;

@Service
public class PixStrategy implements Payment {
    private final String PAYMENT_TYPE = "PIX";


    @Override
    public boolean verify(String paymentType) {
        return paymentType.equals(PAYMENT_TYPE);
    }

    @Override
    public String execute() {
        return "pagando com PIX";
    }
}
