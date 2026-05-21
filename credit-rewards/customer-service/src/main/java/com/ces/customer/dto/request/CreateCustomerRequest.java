package com.ces.customer.dto.request;

import java.time.LocalDate;

public record CreateCustomerRequest(
		
		 String name,
		
		 String email,
		
		 LocalDate associationDate
		
		
		) {

}
