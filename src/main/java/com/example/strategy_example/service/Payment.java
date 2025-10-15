package com.example.strategy_example.service;

import org.springframework.stereotype.Service;

@Service
public interface Payment {
    public boolean verify(String paymentType);

    public String execute();
}
