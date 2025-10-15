package com.example.strategy_example.controller;

import com.example.strategy_example.service.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private List<Payment> payments;

    @GetMapping
    public String test(@RequestParam("payment") String paymentType) {
        return payments.stream()
                .filter(payment -> payment.verify(paymentType))
                .findFirst()
                .map(Payment::execute)
                .orElse("Pagamento não localizado");
    }
}
