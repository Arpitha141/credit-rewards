package com.ces.customer.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ces.customer.dto.request.CreateCustomerRequest;
import com.ces.customer.dto.response.ApiResponse;
import com.ces.customer.dto.response.CustomerResponse;
import com.ces.customer.entity.Customer;
import com.ces.customer.enums.CustomerType;
import com.ces.customer.exception.BusinessRuleViolationException;
import com.ces.customer.exception.ResourceNotFoundException;
import com.ces.customer.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {
	
	private final CustomerRepository customerRepository;
	
	public CustomerServiceImpl(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	@Override
	public ApiResponse<CustomerResponse> createCustomer(CreateCustomerRequest request) {
		
		if(customerRepository.existsByEmailAndDeletedFalse(request.email())) {
			throw new BusinessRuleViolationException(
					"Customer with email " +request.email() + "already exists");
		}
		
		var deletedCustomerOpt = customerRepository.findByEmailAndDeletedTrue(request.email());
		
		if(deletedCustomerOpt.isPresent()) {
			Customer customer = deletedCustomerOpt.get();
			
			customer.setDeleted(false);
			
			Customer restored = customerRepository.save(customer);
			
			return new ApiResponse<>("Customer Restored sucessfully", 
					mapToResponse(restored));
			
		}
		
		Customer customer = new Customer();
		customer.setName(request.name());
		customer.setEmail(request.email());
		customer.setAssociationDate(request.associationDate());
		customer.setCustomerType(calculateCustomerType(request.associationDate()));
		customer.setDeleted(false);
		customer.setCreatedAt(LocalDateTime.now());
		
		Customer savedCustomer = customerRepository.save(customer);
		return new ApiResponse<>("Customer created successfully", mapToResponse(savedCustomer));
	}

	@Override
	public Page<CustomerResponse> getAllCustomer(Pageable pageable) {
		return customerRepository.findByDeletedFalse(pageable)
				.map(this::mapToResponse);
		
	}

	@Override
	public CustomerResponse getCustomerById(Long id) {
		Customer customer = customerRepository.findByIdAndDeletedFalse(id).orElseThrow(
				()->new ResourceNotFoundException(
						"Customer not found with id : " +id));
		;
		return mapToResponse(customer);
	}

	@Override
	public Page<CustomerResponse> searchByName(String name, Pageable pageable) {
		return customerRepository.searchByName(name, pageable)
				.map(this::mapToResponse);
		
	}

	@Override
	public void deleteCustomer(Long id) {
		
		Customer customer = customerRepository.findByIdAndDeletedFalse(id)
				.orElseThrow(()->new ResourceNotFoundException(
						"Customer not found with id : " +id));
		
		customer.setDeleted(true);
		customerRepository.save(customer);

	}

	private CustomerType calculateCustomerType(LocalDate associationDate) {
		int yearsAssociated = Period.between(associationDate, LocalDate.now()).getYears();
		
		return yearsAssociated >= 3 ? CustomerType.PREMIUM : CustomerType.REGULAR;
	}
	
	
	private CustomerResponse mapToResponse(Customer customer) {
		
		return new CustomerResponse(customer.getId(),
				customer.getName(),
				customer.getEmail(),
				customer.getAssociationDate(),
				customer.getCustomerType());
	}
}
