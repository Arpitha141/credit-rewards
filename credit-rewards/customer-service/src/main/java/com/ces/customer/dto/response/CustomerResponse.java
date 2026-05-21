package com.ces.customer.dto.response;

import java.time.LocalDate;

import com.ces.customer.enums.CustomerType;

public record CustomerResponse(
		Long id,
		String name,
		String email,
		LocalDate associationDate,
		CustomerType customerType) {

}
