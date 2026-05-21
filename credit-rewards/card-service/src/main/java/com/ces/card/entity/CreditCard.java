package com.ces.card.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="credit_card")
public class CreditCard {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="card_number" , unique = true, nullable=false)
	private String cardNumber;
	
	@Column(name="card_holder_name" , nullable = false)
	private String cardHolderName;
	
	@Column(name="expiry_date" , nullable = false)
	private LocalDate exipryDate;
	
	@Column(name="customer_id" , nullable = false)
	private Long customerId;
	
	@CreationTimestamp
	@Column(name="created_at" , nullable = false)
	private LocalDateTime createdAt;
	
	private boolean deleted = false;
	
	public CreditCard() {}

	public CreditCard(String cardNumber, String cardHolderName, LocalDate exipryDate, Long customerId
			) {
		super();
		this.cardNumber = cardNumber;
		this.cardHolderName = cardHolderName;
		this.exipryDate = exipryDate;
		this.customerId = customerId;
		this.createdAt = LocalDateTime.now();
		this.deleted = false;
	}

	public Long getId() {
		return id;
	}

	public String getCardNumber() {
		return cardNumber;
	}

	public String getCardHolderName() {
		return cardHolderName;
	}

	public LocalDate getExipryDate() {
		return exipryDate;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public boolean isDeleted() {
		return deleted;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}

	public void setExipryDate(LocalDate exipryDate) {
		this.exipryDate = exipryDate;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}
	
	
}
