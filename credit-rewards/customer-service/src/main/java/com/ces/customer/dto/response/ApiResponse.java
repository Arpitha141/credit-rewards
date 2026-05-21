package com.ces.customer.dto.response;

public record ApiResponse<T>(String name,
		T data) {

}
