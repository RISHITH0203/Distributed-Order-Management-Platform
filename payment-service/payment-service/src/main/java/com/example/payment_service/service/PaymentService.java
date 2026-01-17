package com.example.payment_service.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.payment_service.config.RestTemplateConfig;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class PaymentService {
	@Autowired
	private RestTemplateConfig template;
	
	
	@CircuitBreaker(name="orderService", fallbackMethod="fallback") 
	@Retry(name="orderService") 
    public Map<String, Object> getOrder(String id) {
       String url = "http://ORDER-SERVICE/order/" + id;
       return template.restTemplate().getForObject(url, Map.class);
    }
	
	public Map<String, Object> fallback(String id, Throwable ex) {

        Map<String, Object> response = new HashMap<>();
        response.put("id", id);
        response.put("item", "fallback-item");
        response.put("price", 0);
        response.put("instance", "fallback-response: SERVICES NOT AVAILABLE");

        return response;
    }
}
