package com.example.order_service.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderServiceController {
	@Value("${app.instance}")
	    private String instance;
	    @GetMapping("/order/{id}")
	    public Map<String, Object> getOrder(@PathVariable String id) {
	        Map<String, Object> order = new HashMap();
	        order.put("id", "123");
	        order.put("item", "Laptop");
	        order.put("instance",instance);
	        order.put("price", 55000);
	        return order;
	    
	}
}
