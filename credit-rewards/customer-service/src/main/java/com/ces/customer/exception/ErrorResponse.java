package com.ces.customer.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public record ErrorResponse(
		String errorCode,
		String message,
		LocalDateTime timeStamp,
		Map<String, String> details) {
	
	public ErrorResponse(String errorCode , String message) {
		this(errorCode,message,LocalDateTime.now(),new HashMap<>());
	}

}
