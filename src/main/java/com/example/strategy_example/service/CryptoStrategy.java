package com.example.strategy_example.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CryptoStrategy implements Payment {
    private final List<String> PAYMENT_TYPE = List.of("Bitcoin", "Ethereum");


    @Override
    public boolean verify(String paymentType) {
        return PAYMENT_TYPE.stream().anyMatch(payment -> payment.equals(paymentType));
    }

    @Override
    public String execute() {
        return "pagando com cripto";
    }
}
