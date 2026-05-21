package com.ces.card.dto;

import java.time.LocalDate;

public record AddCreditCardRequest(
		
		Long customerId,
		
		String cardNumber,
		
		String cardHolderName,
		
		LocalDate expiryDate) {

}
