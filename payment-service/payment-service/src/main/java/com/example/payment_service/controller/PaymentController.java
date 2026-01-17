package com.example.payment_service.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.payment_service.service.PaymentService;

@RestController
@RequestMapping("/payments/api")
public class PaymentController {
	@Autowired
    private PaymentService paymentservice;
	@GetMapping("/order/{id}")
	public Map<String, Object> getOrder(@PathVariable String id) {
        return paymentservice.getOrder(id);
}
	
}	
