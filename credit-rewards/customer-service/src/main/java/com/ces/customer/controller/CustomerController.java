package com.ces.customer.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ces.customer.dto.request.CreateCustomerRequest;
import com.ces.customer.dto.response.ApiResponse;
import com.ces.customer.dto.response.CustomerResponse;
import com.ces.customer.service.CustomerServiceImpl;

@RestController
@RequestMapping("/customers")
public class CustomerController {
	
	private final CustomerServiceImpl customerService;
	
	public CustomerController(CustomerServiceImpl customerService) {
		this.customerService = customerService;
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(@RequestBody CreateCustomerRequest request){
		
	ApiResponse<CustomerResponse> resonse = customerService.createCustomer(request);
		
		return ResponseEntity.status(org.springframework.http.HttpStatus.CREATED).body(resonse);
	}
	
	@GetMapping
	public ResponseEntity<Page<CustomerResponse>> getAllCustomer(
			@RequestParam(defaultValue ="0") int page, 
			@RequestParam(defaultValue = "20") int size){
		Pageable pageable = PageRequest.of(page, size);
		Page<CustomerResponse> customers = customerService.getAllCustomer(pageable);
		return ResponseEntity.ok(customers);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id){
		CustomerResponse customer = customerService.getCustomerById(id);
		return ResponseEntity.ok(customer);
	}
	
	@GetMapping("/search/name")
	public ResponseEntity<Page<CustomerResponse>> searchByName(
			@RequestParam String name,
			@RequestParam(defaultValue="0") int page,
			@RequestParam(defaultValue="20") int size){
		Pageable pageable = PageRequest.of(page, size);
		Page<CustomerResponse> customers = customerService.searchByName(name, pageable);
		
		return ResponseEntity.ok(customers);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCustomer(@PathVariable Long id){
		customerService.deleteCustomer(id);
		return ResponseEntity.noContent().build();
	}
	

}
