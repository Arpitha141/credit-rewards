package com.ces.customer.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ces.customer.enums.CustomerType;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	
	private String email;
	
	private LocalDate associationDate;
	
	private CustomerType customerType;
	
	private boolean deleted = false;
	
	private LocalDateTime createdAt;
	
	public Customer() {}

	public Customer(Long id, String name, String email, LocalDate associationDate, CustomerType customerType,
			boolean deleted, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.associationDate = associationDate;
		this.customerType = customerType;
		this.deleted = deleted;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public LocalDate getAssociationDate() {
		return associationDate;
	}

	public CustomerType getCustomerType() {
		return customerType;
	}

	public boolean isDeleted() {
		return deleted;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setAssociationDate(LocalDate associationDate) {
		this.associationDate = associationDate;
	}

	public void setCustomerType(CustomerType customerType) {
		this.customerType = customerType;
	}

	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
	
	
}
