package com.ces.customer.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ces.customer.dto.request.CreateCustomerRequest;
import com.ces.customer.dto.response.ApiResponse;
import com.ces.customer.dto.response.CustomerResponse;

public interface CustomerService {
	
	public ApiResponse<CustomerResponse> createCustomer(CreateCustomerRequest request);
	
	public Page<CustomerResponse> getAllCustomer(Pageable pageable);
	
	public CustomerResponse getCustomerById(Long id);
	
	public Page<CustomerResponse> searchByName(String name, Pageable pageable);
	
	public void deleteCustomer(Long id);
}
