package com.ces.card.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ces.card.dto.AddCreditCardRequest;
import com.ces.card.entity.CreditCard;
import com.ces.card.service.CreditCardServiceImpl;

@RestController
@RequestMapping("/credit-cards")
public class CreditCardController {
	
	private final CreditCardServiceImpl creditCardService;
	
	public CreditCardController(CreditCardServiceImpl creditCardService) {
		this.creditCardService = creditCardService;
	}
	
	@PostMapping
	public ResponseEntity<CreditCard> addCreditCard(@RequestBody AddCreditCardRequest request){
		CreditCard creditCard = creditCardService.addCreditCard(request);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(creditCard);
		
	}

	
	@GetMapping("/customer/{customerId}")
	public ResponseEntity<List<CreditCard>> getCustomerCreditCards(@PathVariable Long customerId) {
		List<CreditCard> cards = creditCardService.getCustomerCreditCards(customerId);
		return ResponseEntity.ok(cards);
	}
	 
}
