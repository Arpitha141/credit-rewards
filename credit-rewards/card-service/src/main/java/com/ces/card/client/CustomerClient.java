package com.ces.card.client;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service" 
, url = "http://localhost:8081")
public interface CustomerClient {
	
	@GetMapping("/customers/{id}")
	Map<String , Object> getCustomerById(@PathVariable Long id);

}
