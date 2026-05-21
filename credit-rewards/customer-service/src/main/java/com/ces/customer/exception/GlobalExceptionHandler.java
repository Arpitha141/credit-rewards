package com.ces.customer.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex){
		ErrorResponse error = new ErrorResponse(
				"Customer Not Found",
				ex.getMessage());
		return  ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(error);
		
	
	}
	
	@ExceptionHandler(BusinessRuleViolationException.class)
	public ResponseEntity<ErrorResponse> handleBusinessRuleViolationException(BusinessRuleViolationException ex){
		ErrorResponse error = new ErrorResponse("Transaction already processed", ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

}
